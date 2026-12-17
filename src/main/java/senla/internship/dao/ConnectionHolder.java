package senla.internship.dao;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import senla.internship.exception.DatabaseException;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Proxy;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

@Component
public final class ConnectionHolder implements DisposableBean {
    private static final Logger log = LoggerFactory.getLogger(ConnectionHolder.class);

    private static final int MAX_POOL_SIZE = 10;

    private final String url;
    private final String username;
    private final String password;

    private final BlockingQueue<Connection> pool = new ArrayBlockingQueue<>(MAX_POOL_SIZE);

    // Все открытые физические соединения — для закрытия при остановке.
    private final List<Connection> realConnections = new CopyOnWriteArrayList<>();

    private final AtomicBoolean closed = new AtomicBoolean(false);

    private final ThreadLocal<Connection> currentConnection = new ThreadLocal<>();

    public ConnectionHolder(@Value("${db.url}") String url,
                            @Value("${db.username}") String username,
                            @Value("${db.password}") String password) {
        this.url = url;
        this.username = username;
        this.password = password;
    }

    public Connection getConnection() {
        if (closed.get()) {
            throw new IllegalStateException("Пул соединений уже закрыт");
        }
        Connection connection = currentConnection.get();
        if (connection == null) {
            return acquire();
        }
        if (isClosed(connection)) {
            // Коннект закреплён за потоком транзакцией: переоткрывать его в рамках транзакции нельзя.
            throw new DatabaseException("Соединение, открытое транзакцией, оказалось закрыто");
        }
        return connection;
    }

    public Connection beginTransaction() {
        if (closed.get()) {
            throw new IllegalStateException("Пул соединений уже закрыт");
        }
        Connection connection = acquire();
        try {
            connection.setAutoCommit(false);
        } catch (SQLException e) {
            closeConnection(connection);
            throw new DatabaseException("Не удалось начать транзакцию.", e);
        }
        currentConnection.set(connection);
        log.debug("Транзакция начата в потоке {}", Thread.currentThread().getName());
        return connection;
    }

    public void endTransaction(boolean success) {
        Connection connection = currentConnection.get();
        if (connection == null) {
            return;
        }
        currentConnection.remove();
        if (closed.get()) {
            closeConnection(connection);
            return;
        }
        try {
            if (success) {
                connection.commit();
            } else {
                connection.rollback();
            }
        } catch (SQLException e) {
            throw new DatabaseException("Ошибка при завершении транзакции.", e);
        } finally {
            release(connection);
        }
    }

    @Override
    public void destroy() {
        if (!closed.compareAndSet(false, true)) {
            return;
        }
        realConnections.forEach(this::closeConnection);
        realConnections.clear();
        pool.clear();
        log.info("Пул соединений закрыт");
    }

    private Connection acquire() {
        Connection candidate;
        while ((candidate = pool.poll()) != null) {
            if (!isClosed(candidate)) {
                return candidate;
            }
            closeConnection(candidate);   // мёртвое соединение дальше не используется
        }
        if (realConnections.size() >= MAX_POOL_SIZE) {
            throw new DatabaseException("Пул соединений исчерпан: лимит " + MAX_POOL_SIZE);
        }
        Connection real;
        try {
            real = DriverManager.getConnection(url, username, password);
        } catch (SQLException e) {
            throw new DatabaseException("Не удалось открыть соединение с БД.", e);
        }
        realConnections.add(real);
        log.debug("Открыто новое соединение с БД, всего открыто: {}", realConnections.size());
        return wrap(real);
    }

    // Возврат в пул: сбрасывает autoCommit и кладёт в очередь, иначе закрывает
    private void release(Connection connection) {
        try {
            connection.setAutoCommit(true);
            if (!closed.get() && pool.offer(connection)) {
                return;
            }
        } catch (SQLException e) {
            log.debug("Не удалось сбросить autoCommit: {}", e.getMessage());
        }
        closeConnection(connection);
    }

    private void closeConnection(Connection connection) {
        Connection real = real(connection);
        realConnections.remove(real);
        try {
            real.close();
        } catch (SQLException e) {
            log.debug("Соединение уже закрыто: {}", e.getMessage());
        }
    }

    private static boolean isClosed(Connection connection) {
        try {
            return connection.isClosed();
        } catch (SQLException e) {
            return true;
        }
    }

    private static Connection real(Connection connection) {
        try {
            return connection.unwrap(Connection.class);
        } catch (SQLException e) {
            return connection;
        }
    }

    private Connection wrap(Connection real) {
        return (Connection) Proxy.newProxyInstance(
                Connection.class.getClassLoader(),
                new Class<?>[]{Connection.class},
                (proxy, method, args) -> {
                    if (method.getName().equals("close")) {
                        if (currentConnection.get() == proxy) {
                            return null;
                        }
                        release((Connection) proxy);
                        return null;
                    }
                    if (method.getName().equals("unwrap")
                            && args != null && args.length == 1 && args[0] == Connection.class) {
                        return real;
                    }
                    try {
                        return method.invoke(real, args);
                    } catch (InvocationTargetException e) {
                        throw e.getCause();
                    }
                });
    }
}

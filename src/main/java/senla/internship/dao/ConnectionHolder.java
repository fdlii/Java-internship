package senla.internship.dao;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import senla.internship.exception.DatabaseException;

import javax.sql.DataSource;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Proxy;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;

@Component
public final class ConnectionHolder implements DisposableBean {
    private static final Logger log = LoggerFactory.getLogger(ConnectionHolder.class);
    private static final int DEFAULT_POOL_SIZE = 10;
    private final BlockingQueue<Connection> pool = new ArrayBlockingQueue<>(DEFAULT_POOL_SIZE);

    // Фиксация реальных соединений для их уничтожения при закрытии контекста
    private final List<Connection> realConnections = new ArrayList<>(DEFAULT_POOL_SIZE);
    private final AtomicBoolean closed = new AtomicBoolean(false);

    private static ThreadLocal<Connection> CURRENT_CONNECTION = new ThreadLocal<>();

    public ConnectionHolder(@Value("${db.url}") String url,
                            @Value("${db.username}") String username,
                            @Value("${db.password}") String password) {
        for (int i = 0; i < DEFAULT_POOL_SIZE; i++) {
            Connection real = open(url, username, password);
            realConnections.add(real);
            pool.add(wrap(real));
        }
    }

    public Connection getConnection() {
        if (closed.get()) {
            throw new IllegalStateException("Пул соединений уже закрыт");
        }
        Connection connection = CURRENT_CONNECTION.get();
        if (connection != null) {
            return connection;
        }
        try {
            return pool.take();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new DatabaseException("Не удалось получить соединение из пула.", e);
        }
    }

    public Connection beginTransaction() {
        if (closed.get()) {
            throw new IllegalStateException("Пул соединений уже закрыт");
        }
        Connection connection = null;
        try {
            connection = pool.take();
        } catch (InterruptedException e) {
            throw new DatabaseException("Не удалось получить соединение из пула.", e);
        }
        try {
            connection.setAutoCommit(false);
        } catch (SQLException e) {
            throw new DatabaseException("Ошибка при подключении к БД.", e);
        }
        CURRENT_CONNECTION.set(connection);
        return connection;
    }

    public void endTransaction(boolean success) {
        if (closed.get()) {
            throw new IllegalStateException("Пул соединений уже закрыт");
        }
        Connection connection = CURRENT_CONNECTION.get();
        if (connection == null) {
            return;
        }
        try {
            if (success) {
                connection.commit();
            }
            else {
                connection.rollback();
            }
        }
        catch (SQLException e) {
            throw new DatabaseException("Ошибка при подключении к БД.", e);
        }
        finally {
            CURRENT_CONNECTION.remove();
            release(connection);
        }
    }

    private void release(Connection connection) {
        try {
            connection.setAutoCommit(true);
        } catch (SQLException e) {
            throw new DatabaseException("Ошибка при подключении к БД.", e);
        }
        pool.offer(connection);
    }

    private static Connection open(String url, String username, String password) {
        try {
            return DriverManager.getConnection(url, username, password);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private Connection wrap(Connection real) {
        return (Connection) Proxy.newProxyInstance(
                Connection.class.getClassLoader(),
                new Class<?>[]{Connection.class},
                (proxy, method, args) -> {
                    if (method.getName().equals("close")) {
                        if (CURRENT_CONNECTION.get() == proxy) {
                            return null;
                        }
                        release((Connection) proxy);
                        return null;
                    }
                    try {
                        return method.invoke(real, args);
                    } catch (InvocationTargetException e) {
                        throw e.getCause();
                    }
                });
    }

    @Override
    public void destroy() throws Exception {
        if (!closed.compareAndSet(false, true)) {
            return;
        }

        for (Connection real : realConnections) {
            try {
                if (!real.getAutoCommit()) {
                    real.rollback();
                }
            } catch (SQLException e) {
                log.warn("Не удалось откатить транзакцию при закрытии пула", e);
            }
            try {
                real.close();
            } catch (SQLException e) {
                log.warn("Не удалось закрыть соединение", e);
            }
        }
        realConnections.clear();
        pool.clear();
        log.info("Пул соединений закрыт");
    }
}

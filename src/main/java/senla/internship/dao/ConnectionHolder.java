package senla.internship.dao;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Proxy;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

@Component
public final class ConnectionHolder {
    private static final int DEFAULT_POOL_SIZE = 10;

    private final BlockingQueue<Connection> pool = new ArrayBlockingQueue<>(DEFAULT_POOL_SIZE);

    public ConnectionHolder(@Value("${db.url}") String url,
                            @Value("${db.username}") String username,
                            @Value("${db.password}") String password) {
        for (int i = 0; i < DEFAULT_POOL_SIZE; i++) {
            pool.add(wrap(open(url, username, password)));
        }
    }

    public Connection getConnection() {
        try {
            return pool.take();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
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
                        pool.offer((Connection) proxy);
                        return null;
                    }
                    try {
                        return method.invoke(real, args);
                    } catch (InvocationTargetException e) {
                        throw e.getCause();
                    }
                });
    }
}

package senla.internship.config;

import liquibase.integration.spring.SpringLiquibase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;
import org.springframework.core.env.Profiles;
import senla.internship.dao.ConnectionHolder;

import javax.sql.DataSource;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.logging.Logger;

@Configuration
public class LiquibaseConfig {

    @Bean
    public SpringLiquibase liquibase(DataSource dataSource, Environment environment) {
        SpringLiquibase liquibase = new SpringLiquibase();
        liquibase.setDataSource(dataSource);
        liquibase.setChangeLog(environment.acceptsProfiles(Profiles.of("seed"))
                ? "classpath:changelogs/changelog-seed.xml"
                : "classpath:changelogs/changelog.xml");
        liquibase.setDefaultSchema("public");
        liquibase.setLiquibaseSchema("public");

        return liquibase;
    }

    @Bean
    public DataSource dataSource(ConnectionHolder connectionHolder) {
        return new DataSource() {
            @Override public Connection getConnection() { return connectionHolder.getConnection(); }
            @Override public Connection getConnection(String u, String p) { return connectionHolder.getConnection(); }
            @Override public PrintWriter getLogWriter() { return null; }
            @Override public void setLogWriter(PrintWriter out) { }
            @Override public void setLoginTimeout(int seconds) { }
            @Override public int getLoginTimeout() { return 0; }
            @Override public Logger getParentLogger() { return Logger.getGlobal(); }
            @Override public <T> T unwrap(Class<T> iface) throws SQLException { throw new SQLException("не поддерживается"); }
            @Override public boolean isWrapperFor(Class<?> iface) { return false; }
        };
    }
}
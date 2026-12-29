package senla.internship.config;

import liquibase.integration.spring.SpringLiquibase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.core.env.Profiles;

import javax.sql.DataSource;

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
}
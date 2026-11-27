package senla.internship.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan("senla.internship")
@PropertySource("classpath:application.properties")
public class BaseConfiguration {
}

package senla.internship.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan("senla.internship")
@PropertySource("classpath:application.properties")
@EnableAspectJAutoProxy
public class BaseConfig {

}
package senla.internship;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import senla.internship.config.BaseConfiguration;
import senla.internship.controller.UserController;

public class Application
{
    public static void main( String[] args )
    {
        ApplicationContext applicationContext = new AnnotationConfigApplicationContext(BaseConfiguration.class);
        UserController userController = (UserController) applicationContext.getBean(UserController.class);
        System.out.println(userController.execute());
    }
}

package senla.internship;

import senla.internship.controller.UserController;

public class App
{
    public static void main( String[] args )
    {
        UserController userController = (UserController) IoCContainer.getBean(UserController.class);
        System.out.println(userController.execute());
    }
}

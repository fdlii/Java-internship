package senla.internship.controller;

import senla.internship.Autowire;
import senla.internship.Component;
import senla.internship.service.ServiceInterface;

@Component
public class UserController {
    private final ServiceInterface service;

    @Autowire
    public UserController(ServiceInterface service) {
        this.service = service;
    }

    public String execute() {
        System.out.println("Выполнение метода контроллера.");
        return service.execute();
    }
}

package senla.internship.repository;

import senla.internship.Autowire;
import senla.internship.Component;
import senla.internship.util.ParametersHolder;

@Component
public class UserRepository implements DatabaseInterface {
    @Autowire
    private ParametersHolder parametersHolder;

    @Override
    public String execute() {
        System.out.println("Выполнение метода репозитория.");
        return parametersHolder.getSomeText();
    }
}

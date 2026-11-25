package senla.internship.service;

import senla.internship.Autowire;
import senla.internship.Component;
import senla.internship.repository.DatabaseInterface;

@Component
public class UserService implements ServiceInterface {
    private DatabaseInterface database;

    public UserService() {}

    @Autowire
    public void setDatabase(DatabaseInterface database) {
        this.database = database;
    }

    @Override
    public String execute() {
        System.out.println("Выполнение метода сервиса.");
        return database.execute();
    }
}

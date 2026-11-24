package senla.internship.util;

import senla.internship.Component;
import senla.internship.Value;

@Component
public class ParametersHolderImpl extends ParametersHolder {
    @Value("my.param.db")
    private String someText;

    public ParametersHolderImpl() {}

    @Override
    public String getSomeText() {
        System.out.println("Выполнение метода класса-утилиты.");
        return someText;
    }
}

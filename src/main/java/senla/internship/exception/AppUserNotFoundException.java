package senla.internship.exception;

public class AppUserNotFoundException extends EntityNotFoundException {
    public AppUserNotFoundException(long id) {
        super("Пользователь с идентификатором " + id + " не найден");
    }
}

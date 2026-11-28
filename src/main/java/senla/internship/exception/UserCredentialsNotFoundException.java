package senla.internship.exception;

public class UserCredentialsNotFoundException extends EntityNotFoundException {
    public UserCredentialsNotFoundException(long id) {
        super("Учётные данные с идентификатором " + id + " не найдены");
    }
}

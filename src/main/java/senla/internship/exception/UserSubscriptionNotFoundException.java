package senla.internship.exception;

public class UserSubscriptionNotFoundException extends EntityNotFoundException {
    public UserSubscriptionNotFoundException(long id) {
        super("Подписка пользователя с идентификатором " + id + " не найдена");
    }
}

package senla.internship.exception;

public class SubscriptionNotFoundException extends EntityNotFoundException {
    public SubscriptionNotFoundException(long id) {
        super("Подписка с идентификатором " + id + " не найдена");
    }
}

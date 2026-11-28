package senla.internship.exception;

public class RoomNotFoundException extends EntityNotFoundException {
    public RoomNotFoundException(long id) {
        super("Комната с идентификатором " + id + " не найдена");
    }
}

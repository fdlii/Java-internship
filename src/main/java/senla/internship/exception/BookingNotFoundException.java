package senla.internship.exception;

public class BookingNotFoundException extends EntityNotFoundException {
    public BookingNotFoundException(long id) {
        super("Бронирование с идентификатором " + id + " не найдено");
    }
}

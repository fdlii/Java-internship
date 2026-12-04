package senla.internship.repository.interfaces;

import senla.internship.entity.Booking;

import java.util.List;
import java.util.Optional;

public interface IBookingRepository {
    Optional<Booking> findBookingById(long id);
    List<Booking> findAllBookings();
    long createBooking(Booking booking);
    long updateBooking(long id, Booking booking);
    long deleteBooking(long id);
}

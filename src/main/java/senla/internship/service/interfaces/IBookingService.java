package senla.internship.service.interfaces;

import senla.internship.model.input.CreateBookingInputDTO;
import senla.internship.model.input.UpdateBookingInputDTO;
import senla.internship.model.output.BookingOutputDTO;

import java.util.List;

public interface IBookingService {
    BookingOutputDTO findBookingById(long id);
    List<BookingOutputDTO> findAllBookings();
    long createBooking(CreateBookingInputDTO booking);
    long updateBooking(long id, UpdateBookingInputDTO booking);
    long deleteBooking(long id);
}

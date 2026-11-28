package senla.internship.service.interfaces;

import senla.internship.dto.request.BookingRequestDTO;
import senla.internship.dto.response.BookingResponseDTO;

import java.util.List;

public interface IBookingService {
    BookingResponseDTO findBookingById(long id);
    List<BookingResponseDTO> findAllBookings();
    long createBooking(BookingRequestDTO booking);
    long updateBooking(long id, BookingRequestDTO booking);
    long deleteBooking(long id);
}


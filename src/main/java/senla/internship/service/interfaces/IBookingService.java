package senla.internship.service.interfaces;

import senla.internship.dto.request.CreateBookingRequestDTO;
import senla.internship.dto.request.UpdateBookingRequestDTO;
import senla.internship.dto.response.BookingResponseDTO;

import java.util.List;

public interface IBookingService {
    BookingResponseDTO findBookingById(long id);
    List<BookingResponseDTO> findAllBookings();
    long createBooking(CreateBookingRequestDTO booking);
    long updateBooking(long id, UpdateBookingRequestDTO booking);
    long deleteBooking(long id);
}


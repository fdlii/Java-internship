package senla.internship.service.interfaces;

import senla.internship.dto.request.CreateBookingRequestDTO;
import senla.internship.dto.request.UpdateBookingRequestDTO;
import senla.internship.dto.response.BookingResponseDTO;
import senla.internship.exception.AppUserNotFoundException;
import senla.internship.exception.BookingNotFoundException;
import senla.internship.exception.RoomNotFoundException;

import java.util.List;

public interface IBookingService {
    BookingResponseDTO findBookingById(long id) throws BookingNotFoundException;
    List<BookingResponseDTO> findAllBookings();
    long createBooking(CreateBookingRequestDTO booking) throws AppUserNotFoundException, RoomNotFoundException;
    long updateBooking(long id, UpdateBookingRequestDTO booking) throws BookingNotFoundException;
    long deleteBooking(long id) throws BookingNotFoundException;
}


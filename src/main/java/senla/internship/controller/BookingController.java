package senla.internship.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import senla.internship.dto.request.CreateBookingRequestDTO;
import senla.internship.dto.request.UpdateBookingRequestDTO;
import senla.internship.dto.response.BookingResponseDTO;
import senla.internship.exception.EntityNotFoundException;
import senla.internship.service.interfaces.IBookingService;

import java.util.List;

@Controller
public class BookingController {
    private final IBookingService bookingService;

    @Autowired
    public BookingController(IBookingService bookingService) {
        this.bookingService = bookingService;
    }

    public BookingResponseDTO findBookingById(long id) {
        try {
            return bookingService.findBookingById(id);
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    public List<BookingResponseDTO> findAllBookings() {
        return bookingService.findAllBookings();
    }

    public long createBooking(CreateBookingRequestDTO booking) {
        try {
            return bookingService.createBooking(booking);
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        }
        return -1;
    }

    public long updateBooking(long id, UpdateBookingRequestDTO booking) {
        try {
            return bookingService.updateBooking(id, booking);
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        }
        return -1;
    }

    public long deleteBooking(long id) {
        try {
            return bookingService.deleteBooking(id);
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        }
        return -1;
    }
}

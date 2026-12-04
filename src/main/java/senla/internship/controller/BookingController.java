package senla.internship.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import senla.internship.dto.request.CreateBookingRequestDTO;
import senla.internship.dto.request.UpdateBookingRequestDTO;
import senla.internship.dto.response.BookingResponseDTO;
import senla.internship.service.interfaces.IBookingService;

import java.util.List;

@Controller
public class BookingController {
    private final ObjectMapper objectMapper;
    private final IBookingService bookingService;

    @Autowired
    public BookingController(ObjectMapper objectMapper, IBookingService bookingService) {
        this.objectMapper = objectMapper;
        this.bookingService = bookingService;
    }

    public String findBookingById(long id) throws JsonProcessingException {
        return objectMapper.writeValueAsString(bookingService.findBookingById(id));
    }

    public List<BookingResponseDTO> findAllBookings() {
        return bookingService.findAllBookings();
    }

    public long createBooking(CreateBookingRequestDTO booking) {
        return bookingService.createBooking(booking);
    }

    public long updateBooking(long id, UpdateBookingRequestDTO booking) {
        return bookingService.updateBooking(id, booking);
    }

    public long deleteBooking(long id) {
        return bookingService.deleteBooking(id);
    }
}

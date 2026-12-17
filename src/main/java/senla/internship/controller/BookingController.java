package senla.internship.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import senla.internship.dto.request.CreateBookingRequest;
import senla.internship.dto.request.UpdateBookingRequest;
import senla.internship.dto.response.BookingResponse;
import senla.internship.mapper.BookingMapper;
import senla.internship.service.interfaces.IBookingService;

import java.util.List;

@Controller
public class BookingController {
    private final ObjectMapper objectMapper;
    private final IBookingService bookingService;
    private final BookingMapper bookingMapper;

    @Autowired
    public BookingController(ObjectMapper objectMapper, IBookingService bookingService,
                             BookingMapper bookingMapper) {
        this.objectMapper = objectMapper;
        this.bookingService = bookingService;
        this.bookingMapper = bookingMapper;
    }

    public String findBookingById(long id) throws JsonProcessingException {
        return objectMapper.writeValueAsString(bookingMapper.toResponse(bookingService.findBookingById(id)));
    }

    public List<BookingResponse> findAllBookings() {
        return bookingService.findAllBookings()
                .stream()
                .map(bookingMapper::toResponse)
                .toList();
    }

    public long createBooking(CreateBookingRequest booking) {
        return bookingService.createBooking(bookingMapper.toInputDTO(booking));
    }

    public long updateBooking(long id, UpdateBookingRequest booking) {
        return bookingService.updateBooking(id, bookingMapper.toInputDTO(booking));
    }

    public long deleteBooking(long id) {
        return bookingService.deleteBooking(id);
    }
}

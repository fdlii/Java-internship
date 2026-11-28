package senla.internship.service.implementations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import senla.internship.dto.request.BookingRequestDTO;
import senla.internship.dto.response.BookingResponseDTO;
import senla.internship.repository.interfaces.IAppUserRepository;
import senla.internship.repository.interfaces.IBookingRepository;
import senla.internship.repository.interfaces.IRoomRepository;
import senla.internship.service.interfaces.IBookingService;

import java.util.List;

@Service
public class BookingService implements IBookingService {
    private final IBookingRepository bookingRepository;
    private final IAppUserRepository userRepository;
    private final IRoomRepository roomRepository;

    @Autowired
    public BookingService(IBookingRepository bookingRepository, IAppUserRepository userRepository, IRoomRepository roomRepository) {
        this.bookingRepository = bookingRepository;
        this.userRepository = userRepository;
        this.roomRepository = roomRepository;
    }

    @Override
    public BookingResponseDTO findBookingById(long id) {
        return null;
    }

    @Override
    public List<BookingResponseDTO> findAllBookings() {
        return List.of();
    }

    @Override
    public long createBooking(BookingRequestDTO booking) {
        return 0;
    }

    @Override
    public long updateBooking(long id, BookingRequestDTO booking) {
        return 0;
    }

    @Override
    public long deleteBooking(long id) {
        return 0;
    }
}

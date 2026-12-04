package senla.internship.service.implementations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import senla.internship.dto.request.CreateBookingRequestDTO;
import senla.internship.dto.request.UpdateBookingRequestDTO;
import senla.internship.dto.response.BookingResponseDTO;
import senla.internship.entity.*;
import senla.internship.exception.EntityNotFoundException;
import senla.internship.mapper.BookingMapper;
import senla.internship.repository.interfaces.IAppUserRepository;
import senla.internship.repository.interfaces.IBookingRepository;
import senla.internship.repository.interfaces.IRoomRepository;
import senla.internship.repository.interfaces.IUserSubscriptionRepository;
import senla.internship.service.interfaces.IBookingService;

import java.time.ZonedDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class BookingService implements IBookingService {
    private final IBookingRepository bookingRepository;
    private final IAppUserRepository userRepository;
    private final IRoomRepository roomRepository;
    private final IUserSubscriptionRepository userSubscriptionRepository;
    private final BookingMapper bookingMapper;

    @Autowired
    public BookingService(IBookingRepository bookingRepository,
                          IAppUserRepository userRepository,
                          IRoomRepository roomRepository,
                          IUserSubscriptionRepository userSubscriptionRepository,
                          BookingMapper bookingMapper) {
        this.bookingRepository = bookingRepository;
        this.userRepository = userRepository;
        this.roomRepository = roomRepository;
        this.userSubscriptionRepository = userSubscriptionRepository;
        this.bookingMapper = bookingMapper;
    }

    @Override
    public BookingResponseDTO findBookingById(long id) {
        return bookingMapper.toResponseDTO(bookingRepository.findBookingById(id)
                .orElseThrow(() -> new EntityNotFoundException("Бронирование с идентификатором " + id + " не найдено")));
    }

    @Override
    public List<BookingResponseDTO> findAllBookings() {
        return bookingRepository.findAllBookings()
                .stream()
                .map(bookingMapper::toResponseDTO)
                .toList();
    }

    @Override
    public long createBooking(CreateBookingRequestDTO booking) {
        AppUser appUser = userRepository.findAppUserById(booking.getAppUserId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Пользователь с идентификатором " + booking.getAppUserId() + " не найден"));

        Room room = roomRepository.findRoomById(booking.getRoomId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Комната с идентификатором " + booking.getRoomId() + " не найдена"));

        short capacity;
        double discount;
        if (room.getType() == RoomType.FULL) {
            capacity = room.getCapacity();
        }
        else {
            capacity = booking.getCapacity();
        }

        Optional<UserSubscription> userSubscription = userSubscriptionRepository.findAllUserSubscriptions()
                .stream()
                .filter(us -> us.getAppUser().getId() == appUser.getId())
                .filter(us -> us.getExpiresAt().isAfter(ZonedDateTime.now()))
                .findFirst();
        discount = userSubscription.map(UserSubscription::getFinalDiscount).orElse(0.0);

        Booking entity = Booking.builder()
                .appUser(appUser)
                .room(room)
                .startAt(ZonedDateTime.now())
                .endAt(ZonedDateTime.now().plusHours(booking.getNumberOfHours()))
                .status(BookingStatus.PENDING)
                .capacity(capacity)
                .finalCost(room.getHoursSeatCost() * booking.getNumberOfHours() * capacity * discount)
                .build();
        return bookingRepository.createBooking(entity);
    }

    @Override
    public long updateBooking(long id, UpdateBookingRequestDTO booking) {
        Booking entity = bookingRepository.findBookingById(id)
                .orElseThrow(() -> new EntityNotFoundException("Бронирование с идентификатором " + id + " не найдено"));

        entity.setStartAt(booking.getStartAt());
        entity.setEndAt(booking.getEndAt());
        entity.setStatus(booking.getStatus());
        entity.setCapacity(booking.getCapacity());
        entity.setFinalCost(booking.getFinalCost());
        return bookingRepository.updateBooking(id, entity);
    }

    @Override
    public long deleteBooking(long id) {
        bookingRepository.findBookingById(id)
                .orElseThrow(() -> new EntityNotFoundException("Бронирование с идентификатором " + id + " не найдено"));
        return bookingRepository.deleteBooking(id);
    }
}

package senla.internship.service.implementations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import senla.internship.entity.AppUser;
import senla.internship.entity.Booking;
import senla.internship.entity.BookingStatus;
import senla.internship.entity.Room;
import senla.internship.entity.RoomType;
import senla.internship.entity.UserSubscription;
import senla.internship.exception.EntityNotFoundException;
import senla.internship.mapper.BookingMapper;
import senla.internship.model.input.CreateBookingInputDTO;
import senla.internship.model.input.UpdateBookingInputDTO;
import senla.internship.model.output.BookingOutputDTO;
import senla.internship.dao.interfaces.IAppUserDAO;
import senla.internship.dao.interfaces.IBookingDAO;
import senla.internship.dao.interfaces.IRoomDAO;
import senla.internship.dao.interfaces.IUserSubscriptionDAO;
import senla.internship.service.interfaces.IBookingService;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class BookingService implements IBookingService {
    private final IBookingDAO bookingDAO;
    private final IAppUserDAO appUserDAO;
    private final IRoomDAO roomDAO;
    private final IUserSubscriptionDAO userSubscriptionDAO;
    private final BookingMapper bookingMapper;

    @Autowired
    public BookingService(IBookingDAO bookingDAO,
                          IAppUserDAO appUserDAO,
                          IRoomDAO roomDAO,
                          IUserSubscriptionDAO userSubscriptionDAO,
                          BookingMapper bookingMapper) {
        this.bookingDAO = bookingDAO;
        this.appUserDAO = appUserDAO;
        this.roomDAO = roomDAO;
        this.userSubscriptionDAO = userSubscriptionDAO;
        this.bookingMapper = bookingMapper;
    }

    @Override
    @Transactional
    public BookingOutputDTO findBookingById(long id) {
        return bookingMapper.toOutputDTO(bookingDAO.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Бронирование с идентификатором " + id + " не найдено")));
    }

    @Override
    @Transactional
    public List<BookingOutputDTO> findAllBookings() {
        return bookingDAO.findAll()
                .stream()
                .map(bookingMapper::toOutputDTO)
                .toList();
    }

    @Override
    @Transactional
    public long createBooking(CreateBookingInputDTO booking) {
        AppUser appUser = appUserDAO.findById(booking.appUserId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Пользователь с идентификатором " + booking.appUserId() + " не найден"));

        Room room = roomDAO.findById(booking.roomId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Комната с идентификатором " + booking.roomId() + " не найдена"));

        short capacity = room.getType() == RoomType.FULL ? room.getCapacity() : booking.capacity();

        Optional<UserSubscription> userSubscription = userSubscriptionDAO.findAll()
                .stream()
                .filter(us -> us.getAppUser().getId() == appUser.getId())
                .filter(us -> us.getExpiresAt().isAfter(OffsetDateTime.now()))
                .findFirst();
        double discount = userSubscription.map(UserSubscription::getFinalDiscount).orElse(0.0);

        Booking entity = bookingMapper.toEntity(booking, appUser, room);
        OffsetDateTime startAt = OffsetDateTime.now();
        entity.setStartAt(startAt);
        entity.setEndAt(startAt.plusHours(booking.numberOfHours()));
        entity.setStatus(BookingStatus.PENDING);
        entity.setCapacity(capacity);
        entity.setFinalCost(room.getHoursSeatCost() * booking.numberOfHours() * capacity * (1 - discount));
        return bookingDAO.create(entity);
    }

    @Override
    @Transactional
    public long updateBooking(long id, UpdateBookingInputDTO booking) {
        Booking entity = bookingDAO.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Бронирование с идентификатором " + id + " не найдено"));

        entity.setStartAt(booking.startAt());
        entity.setEndAt(booking.endAt());
        entity.setStatus(booking.status());
        entity.setCapacity(booking.capacity());
        entity.setFinalCost(booking.finalCost());
        return bookingDAO.update(id, entity);
    }

    @Override
    @Transactional
    public long deleteBooking(long id) {
        Booking booking = bookingDAO.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Бронирование с идентификатором " + id + " не найдено"));
        return bookingDAO.delete(booking, OffsetDateTime.now());
    }
}
package senla.internship.dao;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.transaction.annotation.Transactional;
import senla.internship.config.H2Config;
import senla.internship.dao.implementations.jpa.BookingDAO;
import senla.internship.dao.interfaces.IAppUserDAO;
import senla.internship.dao.interfaces.IRoomDAO;
import senla.internship.dao.interfaces.IUserCredentialsDAO;
import senla.internship.entity.AppUser;
import senla.internship.entity.Booking;
import senla.internship.entity.BookingStatus;
import senla.internship.entity.Room;
import senla.internship.entity.RoomType;
import senla.internship.entity.UserCredentials;

import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = H2Config.class)
@Transactional
class BookingDAOTest {

    @Autowired
    private BookingDAO bookingDAO;

    @Autowired
    private IUserCredentialsDAO userCredentialsDAO;

    @Autowired
    private IAppUserDAO appUserDAO;

    @Autowired
    private IRoomDAO roomDAO;

    private AppUser appUser;

    private Room room;

    @BeforeEach
    public void prepareFixtures() {
        appUser = createAppUser();
        room = createRoom();
    }

    @Test
    public void findByStatusAndCapacityFiltersCorrectly() {
        Booking matching = createBooking(BookingStatus.ACTIVE, (short) 3);
        createBooking(BookingStatus.ACTIVE, (short) 1);
        createBooking(BookingStatus.CANCELLED, (short) 3);
        createBooking(BookingStatus.PENDING, (short) 5);

        List<Booking> found = bookingDAO.findByStatusAndCapacity();

        assertThat(found)
                .extracting(Booking::getId)
                .containsExactly(matching.getId());
    }

    @Test
    public void findByStatusAndCapacityReturnsEmptyWhenNoMatches() {
        createBooking(BookingStatus.ACTIVE, (short) 1);
        createBooking(BookingStatus.EXPIRED, (short) 4);

        assertThat(bookingDAO.findByStatusAndCapacity()).isEmpty();
    }

    private AppUser createAppUser() {
        OffsetDateTime now = OffsetDateTime.now();

        UserCredentials credentials = new UserCredentials();
        credentials.setLogin("booking_login");
        credentials.setPasswordHashed("hash");
        credentials.setRole("USER");
        credentials.setCreatedAt(now);
        credentials.setUpdatedAt(now);
        userCredentialsDAO.create(credentials);

        AppUser user = new AppUser();
        user.setUserCredentials(credentials);
        user.setFirstName("Иван");
        user.setMiddleName("Иванович");
        user.setLastName("Тестов");
        user.setEmail("booking@example.com");
        user.setPhone("+70000000000");
        user.setCreatedAt(now);
        user.setUpdatedAt(now);
        appUserDAO.create(user);
        return user;
    }

    private Room createRoom() {
        OffsetDateTime now = OffsetDateTime.now();

        Room entity = new Room();
        entity.setCode("A-101");
        entity.setName("Переговорка Альфа");
        entity.setFloor((short) 1);
        entity.setCapacity((short) 10);
        entity.setBufferMinutes((short) 15);
        entity.setOpensAt(LocalTime.of(9, 0));
        entity.setClosesAt(LocalTime.of(21, 0));
        entity.setType(RoomType.FULL);
        entity.setHoursSeatCost(1200.0);
        entity.setEquipment(List.of("проектор"));
        entity.setCreatedAt(now);
        entity.setUpdatedAt(now);
        roomDAO.create(entity);
        return entity;
    }

    private Booking createBooking(BookingStatus status, short capacity) {
        OffsetDateTime now = OffsetDateTime.now();

        Booking booking = new Booking();
        booking.setAppUser(appUser);
        booking.setRoom(room);
        booking.setStartAt(now);
        booking.setEndAt(now.plusHours(1));
        booking.setStatus(status);
        booking.setCapacity(capacity);
        booking.setFinalCost(1200.0);
        booking.setCreatedAt(now);
        booking.setUpdatedAt(now);
        bookingDAO.create(booking);
        return booking;
    }
}
package senla.internship.repository.implementations;

import lombok.NoArgsConstructor;
import org.springframework.stereotype.Repository;
import senla.internship.entity.Booking;
import senla.internship.repository.interfaces.IBookingRepository;

import java.time.ZonedDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
@NoArgsConstructor
public class BookingRepository implements IBookingRepository {
    private static Map<Long, Booking> bookingDB = new ConcurrentHashMap<>();
    private static AtomicLong counter = new AtomicLong(0);

    @Override
    public Optional<Booking> findBookingById(long id) {
        return Optional.ofNullable(bookingDB.get(id))
                .filter(booking -> booking.getDeletedAt() == null);
    }

    @Override
    public List<Booking> findAllBookings() {
        return bookingDB.values()
                .stream()
                .filter(b -> b.getDeletedAt() == null)
                .toList();
    }

    @Override
    public long createBooking(Booking booking) {
        booking.setId(counter.getAndIncrement());
        bookingDB.put(booking.getId(), booking);
        return booking.getId();
    }

    @Override
    public long updateBooking(long id, Booking booking) {
        booking.setId(id);
        bookingDB.put(id, booking);
        return id;
    }

    @Override
    public long deleteBooking(long id) {
        bookingDB.get(id).setDeletedAt(ZonedDateTime.now());
        return id;
    }
}

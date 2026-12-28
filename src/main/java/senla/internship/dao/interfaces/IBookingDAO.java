package senla.internship.dao.interfaces;

import jakarta.persistence.Query;
import senla.internship.entity.Booking;

import java.time.OffsetDateTime;

public interface IBookingDAO extends IDAO<Booking> {
    void deleteByAppUserId(long id, OffsetDateTime deleteTime);
    void deleteByRoomId(long id, OffsetDateTime deleteTime);
}

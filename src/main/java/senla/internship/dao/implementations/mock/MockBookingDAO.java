package senla.internship.dao.implementations.mock;

import org.springframework.stereotype.Repository;
import senla.internship.dao.interfaces.IBookingDAO;
import senla.internship.entity.Booking;

import java.time.OffsetDateTime;

@Repository
public class MockBookingDAO extends MockAbstractDAO<Booking> implements IBookingDAO {

    @Override
    public void deleteByAppUserId(long id, OffsetDateTime deleteTime) {

    }

    @Override
    public void deleteByRoomId(long id, OffsetDateTime deleteTime) {

    }
}

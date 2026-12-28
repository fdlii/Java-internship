package senla.internship.dao.implementations.jpa;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;
import senla.internship.dao.interfaces.IBookingDAO;
import senla.internship.dao.interfaces.IRoomDAO;
import senla.internship.entity.Room;

import java.time.OffsetDateTime;

@Repository
@Primary
public class RoomDAO extends AbstractDAO<Room> implements IRoomDAO {
    private final IBookingDAO bookingDAO;

    @Autowired
    public RoomDAO(IBookingDAO bookingDAO) {
        super(Room.class);
        this.bookingDAO = bookingDAO;
    }

    @Override
    public long delete(Room room, OffsetDateTime deleteTime) {
        bookingDAO.deleteByRoomId(room.getId(), deleteTime);
        return super.delete(room, deleteTime);
    }
}

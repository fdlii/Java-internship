package senla.internship.dao.implementations.jpa;

import org.springframework.stereotype.Repository;
import senla.internship.dao.interfaces.IRoomDAO;
import senla.internship.entity.Room;

@Repository
public class RoomDAO extends AbstractDAO<Room> implements IRoomDAO {
    public RoomDAO() {
        super(Room.class);
    }
}

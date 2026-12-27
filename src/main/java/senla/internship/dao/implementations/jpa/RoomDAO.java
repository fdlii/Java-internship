package senla.internship.dao.implementations.jpa;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;
import senla.internship.dao.interfaces.IRoomDAO;
import senla.internship.entity.Room;

@Repository
@Primary
public class RoomDAO extends AbstractDAO<Room> implements IRoomDAO {
    public RoomDAO() {
        super(Room.class);
    }
}

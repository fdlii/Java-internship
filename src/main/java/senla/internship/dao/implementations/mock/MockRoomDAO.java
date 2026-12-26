package senla.internship.dao.implementations.mock;

import org.springframework.stereotype.Repository;
import senla.internship.dao.interfaces.IRoomDAO;
import senla.internship.entity.Room;

@Repository
public class MockRoomDAO extends MockAbstractDAO<Room> implements IRoomDAO {

}

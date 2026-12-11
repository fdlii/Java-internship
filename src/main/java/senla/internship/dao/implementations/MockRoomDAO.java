package senla.internship.dao.implementations;

import org.springframework.stereotype.Repository;
import senla.internship.dao.interfaces.IRoomDAO;
import senla.internship.entity.Room;

@Repository
public class MockRoomDAO extends DAO<Room> implements IRoomDAO {

}

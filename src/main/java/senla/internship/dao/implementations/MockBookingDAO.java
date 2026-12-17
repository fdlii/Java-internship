package senla.internship.dao.implementations;

import org.springframework.stereotype.Repository;
import senla.internship.dao.interfaces.IBookingDAO;
import senla.internship.entity.Booking;

@Repository
public class MockBookingDAO extends DAO<Booking> implements IBookingDAO {

}

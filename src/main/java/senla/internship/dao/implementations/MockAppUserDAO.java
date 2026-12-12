package senla.internship.dao.implementations;

import org.springframework.stereotype.Repository;
import senla.internship.dao.interfaces.IAppUserDAO;
import senla.internship.entity.AppUser;

@Repository
public class MockAppUserDAO extends DAO<AppUser> implements IAppUserDAO {

}
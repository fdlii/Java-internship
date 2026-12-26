package senla.internship.dao.implementations.mock;

import org.springframework.stereotype.Repository;
import senla.internship.dao.interfaces.IAppUserDAO;
import senla.internship.entity.AppUser;

@Repository
public class MockAppUserDAO extends MockAbstractDAO<AppUser> implements IAppUserDAO {

}
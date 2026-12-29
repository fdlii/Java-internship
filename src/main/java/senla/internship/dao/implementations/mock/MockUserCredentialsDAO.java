package senla.internship.dao.implementations.mock;

import org.springframework.stereotype.Repository;
import senla.internship.dao.interfaces.IUserCredentialsDAO;
import senla.internship.entity.UserCredentials;

@Repository
public class MockUserCredentialsDAO extends MockAbstractDAO<UserCredentials> implements IUserCredentialsDAO {

}

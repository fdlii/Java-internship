package senla.internship.dao.implementations;

import org.springframework.stereotype.Repository;
import senla.internship.dao.interfaces.IUserCredentialsDAO;
import senla.internship.entity.UserCredentials;

@Repository
public class UserCredentialsDAO extends DAO<UserCredentials> implements IUserCredentialsDAO {

}

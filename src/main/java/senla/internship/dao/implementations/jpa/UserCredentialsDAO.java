package senla.internship.dao.implementations.jpa;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;
import senla.internship.dao.interfaces.IUserCredentialsDAO;
import senla.internship.entity.UserCredentials;

@Repository
@Primary
public class UserCredentialsDAO extends AbstractDAO<UserCredentials> implements IUserCredentialsDAO {
    public UserCredentialsDAO() {
        super(UserCredentials.class);
    }
}

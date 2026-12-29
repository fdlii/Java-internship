package senla.internship.dao.implementations.jpa;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;
import senla.internship.dao.interfaces.IAppUserDAO;
import senla.internship.dao.interfaces.IUserCredentialsDAO;
import senla.internship.entity.UserCredentials;

import java.time.OffsetDateTime;

@Repository
@Primary
public class UserCredentialsDAO extends AbstractDAO<UserCredentials> implements IUserCredentialsDAO {
    private final IAppUserDAO appUserDAO;

    @Autowired
    public UserCredentialsDAO(IAppUserDAO appUserDAO) {
        super(UserCredentials.class);
        this.appUserDAO = appUserDAO;
    }

    @Override
    public long delete(UserCredentials userCredentials, OffsetDateTime deleteTime) {
        appUserDAO.deleteByUserCredentialsId(userCredentials.getId(), deleteTime);
        return super.delete(userCredentials, deleteTime);
    }
}

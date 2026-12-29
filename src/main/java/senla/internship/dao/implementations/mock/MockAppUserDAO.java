package senla.internship.dao.implementations.mock;

import org.springframework.stereotype.Repository;
import senla.internship.dao.interfaces.IAppUserDAO;
import senla.internship.entity.AppUser;

import java.time.OffsetDateTime;

@Repository
public class MockAppUserDAO extends MockAbstractDAO<AppUser> implements IAppUserDAO {

    @Override
    public void deleteByUserCredentialsId(long id, OffsetDateTime deleteTime) {

    }
}
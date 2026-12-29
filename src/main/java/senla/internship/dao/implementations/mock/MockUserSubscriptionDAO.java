package senla.internship.dao.implementations.mock;

import org.springframework.stereotype.Repository;
import senla.internship.dao.interfaces.IUserSubscriptionDAO;
import senla.internship.entity.UserSubscription;

import java.time.OffsetDateTime;

@Repository
public class MockUserSubscriptionDAO extends MockAbstractDAO<UserSubscription> implements IUserSubscriptionDAO {

    @Override
    public void deleteByAppUserId(long id, OffsetDateTime deleteTime) {

    }

    @Override
    public void deleteBySubscriptionId(long id, OffsetDateTime deleteTime) {

    }
}
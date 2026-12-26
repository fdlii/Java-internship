package senla.internship.dao.implementations.mock;

import org.springframework.stereotype.Repository;
import senla.internship.dao.interfaces.IUserSubscriptionDAO;
import senla.internship.entity.UserSubscription;

@Repository
public class MockUserSubscriptionDAO extends MockAbstractDAO<UserSubscription> implements IUserSubscriptionDAO {

}
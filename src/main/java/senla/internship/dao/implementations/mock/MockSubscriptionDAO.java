package senla.internship.dao.implementations.mock;

import org.springframework.stereotype.Repository;
import senla.internship.dao.interfaces.ISubscriptionDAO;
import senla.internship.entity.Subscription;

@Repository
public class MockSubscriptionDAO extends MockAbstractDAO<Subscription> implements ISubscriptionDAO {

}

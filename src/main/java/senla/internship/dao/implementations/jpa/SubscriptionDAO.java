package senla.internship.dao.implementations.jpa;

import org.springframework.stereotype.Repository;
import senla.internship.dao.interfaces.ISubscriptionDAO;
import senla.internship.entity.Subscription;

@Repository
public class SubscriptionDAO extends AbstractDAO<Subscription> implements ISubscriptionDAO {
    public SubscriptionDAO() {
        super(Subscription.class);
    }
}

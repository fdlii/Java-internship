package senla.internship.dao.implementations.jpa;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;
import senla.internship.dao.interfaces.ISubscriptionDAO;
import senla.internship.entity.Subscription;

@Repository
@Primary
public class SubscriptionDAO extends AbstractDAO<Subscription> implements ISubscriptionDAO {
    public SubscriptionDAO() {
        super(Subscription.class);
    }
}

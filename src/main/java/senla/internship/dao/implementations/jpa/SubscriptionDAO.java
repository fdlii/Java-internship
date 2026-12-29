package senla.internship.dao.implementations.jpa;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;
import senla.internship.dao.interfaces.IBookingDAO;
import senla.internship.dao.interfaces.ISubscriptionDAO;
import senla.internship.dao.interfaces.IUserSubscriptionDAO;
import senla.internship.entity.Room;
import senla.internship.entity.Subscription;

import java.time.OffsetDateTime;

@Repository
@Primary
public class SubscriptionDAO extends AbstractDAO<Subscription> implements ISubscriptionDAO {
    private final IUserSubscriptionDAO userSubscriptionDAO;

    @Autowired
    public SubscriptionDAO(IUserSubscriptionDAO userSubscriptionDAO) {
        super(Subscription.class);
        this.userSubscriptionDAO = userSubscriptionDAO;
    }

    @Override
    public long delete(Subscription subscription, OffsetDateTime deleteTime) {
        userSubscriptionDAO.deleteBySubscriptionId(subscription.getId(), deleteTime);
        return super.delete(subscription, deleteTime);
    }
}

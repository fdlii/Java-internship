package senla.internship.repository.interfaces;

import senla.internship.entity.Subscription;

import java.util.List;
import java.util.Optional;

public interface ISubscriptionRepository {
    Optional<Subscription> findSubscriptionById(long id);
    List<Subscription> findAllSubscriptions();
    long createSubscription(Subscription subscription);
    long updateSubscription(long id, Subscription subscription);
    long deleteSubscription(long id);
}

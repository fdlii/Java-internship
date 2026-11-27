package senla.internship.repository.interfaces;

import senla.internship.entity.Subscription;

import java.util.List;

public interface ISubscriptionRepository {
    Subscription findSubscriptionById(long id);
    List<Subscription> findAllSubscriptions();
    long createSubscription(Subscription subscription);
    long updateSubscription(long id, Subscription subscription);
    long deleteSubscription(long id);
}

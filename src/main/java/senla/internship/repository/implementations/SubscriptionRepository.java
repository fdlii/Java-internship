package senla.internship.repository.implementations;

import lombok.NoArgsConstructor;
import org.springframework.stereotype.Repository;
import senla.internship.entity.Subscription;
import senla.internship.repository.interfaces.ISubscriptionRepository;

import java.time.ZonedDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@Repository
@NoArgsConstructor
public class SubscriptionRepository implements ISubscriptionRepository {
    private static Map<Long, Subscription> subscriptionDB = new HashMap<>();
    private static AtomicLong counter = new AtomicLong(0);

    @Override
    public Subscription findSubscriptionById(long id) {
        Subscription subscription = subscriptionDB.get(id);
        if (subscription == null || subscription.getDeletedAt() != null) {
            return null;
        }
        return subscription;
    }

    @Override
    public List<Subscription> findAllSubscriptions() {
        return subscriptionDB.values()
                .stream()
                .filter(s -> s.getDeletedAt() == null)
                .toList();
    }

    @Override
    public long createSubscription(Subscription subscription) {
        subscription.setId(counter.getAndIncrement());
        subscriptionDB.put(subscription.getId(), subscription);
        return subscription.getId();
    }

    @Override
    public long updateSubscription(long id, Subscription subscription) {
        subscription.setId(id);
        subscriptionDB.put(id, subscription);
        return id;
    }

    @Override
    public long deleteSubscription(long id) {
        subscriptionDB.get(id).setDeletedAt(ZonedDateTime.now());
        return id;
    }
}

package senla.internship.repository.implementations;

import lombok.NoArgsConstructor;
import org.springframework.stereotype.Repository;
import senla.internship.entity.UserSubscription;
import senla.internship.repository.interfaces.IUserSubscriptionRepository;

import java.time.ZonedDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@Repository
@NoArgsConstructor
public class UserSubscriptionRepository implements IUserSubscriptionRepository {
    private static Map<Long, UserSubscription> userSubscriptionDB = new HashMap<>();
    private static AtomicLong counter = new AtomicLong(0);

    @Override
    public UserSubscription findUserSubscriptionById(long id) {
        UserSubscription userSubscription = userSubscriptionDB.get(id);
        if (userSubscription == null || userSubscription.getDeletedAt() != null) {
            return null;
        }
        return userSubscription;
    }

    @Override
    public List<UserSubscription> findAllUserSubscriptions() {
        return userSubscriptionDB.values()
                .stream()
                .filter(us -> us.getDeletedAt() == null)
                .toList();
    }

    @Override
    public long createUserSubscription(UserSubscription userSubscription) {
        userSubscription.setId(counter.getAndIncrement());
        userSubscriptionDB.put(userSubscription.getId(), userSubscription);
        return userSubscription.getId();
    }

    @Override
    public long updateUserSubscription(long id, UserSubscription userSubscription) {
        userSubscription.setId(id);
        userSubscriptionDB.put(id, userSubscription);
        return id;
    }

    @Override
    public long deleteUserSubscription(long id) {
        userSubscriptionDB.get(id).setDeletedAt(ZonedDateTime.now());
        return id;
    }
}

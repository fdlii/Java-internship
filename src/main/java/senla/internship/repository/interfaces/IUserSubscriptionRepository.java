package senla.internship.repository.interfaces;

import senla.internship.entity.UserSubscription;

import java.util.List;

public interface IUserSubscriptionRepository {
    UserSubscription findUserSubscriptionById(long id);
    List<UserSubscription> findAllUserSubscriptions();
    long createUserSubscription(UserSubscription userSubscription);
    long updateUserSubscription(long id, UserSubscription userSubscription);
    long deleteUserSubscription(long id);
}

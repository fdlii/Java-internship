package senla.internship.service.interfaces;

import senla.internship.model.input.CreateUserSubscriptionInputDTO;
import senla.internship.model.input.UpdateUserSubscriptionInputDTO;
import senla.internship.model.output.UserSubscriptionOutputDTO;

import java.util.List;

public interface IUserSubscriptionService {
    UserSubscriptionOutputDTO findUserSubscriptionById(long id);
    List<UserSubscriptionOutputDTO> findAllUserSubscriptions();
    long createUserSubscription(CreateUserSubscriptionInputDTO userSubscription);
    long updateUserSubscription(long id, UpdateUserSubscriptionInputDTO userSubscription);
    long deleteUserSubscription(long id);
}

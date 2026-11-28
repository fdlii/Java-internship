package senla.internship.service.interfaces;

import senla.internship.dto.request.UserSubscriptionRequestDTO;
import senla.internship.dto.response.UserSubscriptionResponseDTO;

import java.util.List;

public interface IUserSubscriptionService {
    UserSubscriptionResponseDTO findUserSubscriptionById(long id);
    List<UserSubscriptionResponseDTO> findAllUserSubscriptions();
    long createUserSubscription(UserSubscriptionRequestDTO userSubscription);
    long updateUserSubscription(long id, UserSubscriptionRequestDTO userSubscription);
    long deleteUserSubscription(long id);
}


package senla.internship.service.interfaces;

import senla.internship.dto.request.CreateUserSubscriptionRequestDTO;
import senla.internship.dto.request.UpdateUserSubscriptionRequestDTO;
import senla.internship.dto.response.UserSubscriptionResponseDTO;

import java.util.List;

public interface IUserSubscriptionService {
    UserSubscriptionResponseDTO findUserSubscriptionById(long id);
    List<UserSubscriptionResponseDTO> findAllUserSubscriptions();
    long createUserSubscription(CreateUserSubscriptionRequestDTO userSubscription);
    long updateUserSubscription(long id, UpdateUserSubscriptionRequestDTO userSubscription);
    long deleteUserSubscription(long id);
}


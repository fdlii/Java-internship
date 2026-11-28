package senla.internship.service.interfaces;

import senla.internship.dto.request.CreateUserSubscriptionRequestDTO;
import senla.internship.dto.request.UpdateUserSubscriptionRequestDTO;
import senla.internship.dto.response.UserSubscriptionResponseDTO;
import senla.internship.exception.AppUserNotFoundException;
import senla.internship.exception.SubscriptionNotFoundException;
import senla.internship.exception.UserSubscriptionNotFoundException;

import java.util.List;

public interface IUserSubscriptionService {
    UserSubscriptionResponseDTO findUserSubscriptionById(long id) throws UserSubscriptionNotFoundException;
    List<UserSubscriptionResponseDTO> findAllUserSubscriptions();
    long createUserSubscription(CreateUserSubscriptionRequestDTO userSubscription) throws AppUserNotFoundException, SubscriptionNotFoundException;
    long updateUserSubscription(long id, UpdateUserSubscriptionRequestDTO userSubscription) throws UserSubscriptionNotFoundException;
    long deleteUserSubscription(long id) throws UserSubscriptionNotFoundException;
}


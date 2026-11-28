package senla.internship.service.interfaces;

import senla.internship.dto.request.SubscriptionRequestDTO;
import senla.internship.dto.response.SubscriptionResponseDTO;
import senla.internship.exception.SubscriptionNotFoundException;

import java.util.List;

public interface ISubscriptionService {
    SubscriptionResponseDTO findSubscriptionById(long id) throws SubscriptionNotFoundException;
    List<SubscriptionResponseDTO> findAllSubscriptions();
    long createSubscription(SubscriptionRequestDTO subscription);
    long updateSubscription(long id, SubscriptionRequestDTO subscription) throws SubscriptionNotFoundException;
    long deleteSubscription(long id) throws SubscriptionNotFoundException;
}


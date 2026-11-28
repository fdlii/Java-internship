package senla.internship.service.interfaces;

import senla.internship.dto.request.SubscriptionRequestDTO;
import senla.internship.dto.response.SubscriptionResponseDTO;

import java.util.List;

public interface ISubscriptionService {
    SubscriptionResponseDTO findSubscriptionById(long id);
    List<SubscriptionResponseDTO> findAllSubscriptions();
    long createSubscription(SubscriptionRequestDTO subscription);
    long updateSubscription(long id, SubscriptionRequestDTO subscription);
    long deleteSubscription(long id);
}


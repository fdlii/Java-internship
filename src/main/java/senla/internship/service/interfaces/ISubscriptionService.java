package senla.internship.service.interfaces;

import senla.internship.model.input.SubscriptionInputDTO;
import senla.internship.model.output.SubscriptionOutputDTO;

import java.util.List;

public interface ISubscriptionService {
    SubscriptionOutputDTO findSubscriptionById(long id);
    List<SubscriptionOutputDTO> findAllSubscriptions();
    long createSubscription(SubscriptionInputDTO subscription);
    long updateSubscription(long id, SubscriptionInputDTO subscription);
    long deleteSubscription(long id);
}

package senla.internship.service.implementations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import senla.internship.dto.request.SubscriptionRequestDTO;
import senla.internship.dto.response.SubscriptionResponseDTO;
import senla.internship.repository.implementations.SubscriptionRepository;
import senla.internship.service.interfaces.ISubscriptionService;

import java.util.List;

@Service
public class SubscriptionService implements ISubscriptionService {
    private final SubscriptionRepository subscriptionRepository;

    @Autowired
    public SubscriptionService(SubscriptionRepository subscriptionRepository) {
        this.subscriptionRepository = subscriptionRepository;
    }

    @Override
    public SubscriptionResponseDTO findSubscriptionById(long id) {
        return null;
    }

    @Override
    public List<SubscriptionResponseDTO> findAllSubscriptions() {
        return List.of();
    }

    @Override
    public long createSubscription(SubscriptionRequestDTO subscription) {
        return 0;
    }

    @Override
    public long updateSubscription(long id, SubscriptionRequestDTO subscription) {
        return 0;
    }

    @Override
    public long deleteSubscription(long id) {
        return 0;
    }
}

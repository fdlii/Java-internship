package senla.internship.service.implementations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import senla.internship.dto.request.SubscriptionRequestDTO;
import senla.internship.dto.response.SubscriptionResponseDTO;
import senla.internship.entity.Subscription;
import senla.internship.exception.SubscriptionNotFoundException;
import senla.internship.mapper.SubscriptionMapper;
import senla.internship.repository.interfaces.ISubscriptionRepository;
import senla.internship.service.interfaces.ISubscriptionService;

import java.util.List;

@Service
public class SubscriptionService implements ISubscriptionService {
    private final ISubscriptionRepository subscriptionRepository;
    private final SubscriptionMapper subscriptionMapper;

    @Autowired
    public SubscriptionService(ISubscriptionRepository subscriptionRepository, SubscriptionMapper subscriptionMapper) {
        this.subscriptionRepository = subscriptionRepository;
        this.subscriptionMapper = subscriptionMapper;
    }

    @Override
    public SubscriptionResponseDTO findSubscriptionById(long id) throws SubscriptionNotFoundException {
        Subscription subscription = subscriptionRepository.findSubscriptionById(id);
        if (subscription == null) {
            throw new SubscriptionNotFoundException(id);
        }
        return subscriptionMapper.toResponseDTO(subscription);
    }

    @Override
    public List<SubscriptionResponseDTO> findAllSubscriptions() {
        return subscriptionRepository.findAllSubscriptions()
                .stream()
                .map(subscriptionMapper::toResponseDTO)
                .toList();
    }

    @Override
    public long createSubscription(SubscriptionRequestDTO subscription) {
        Subscription entity = Subscription.builder()
                .name(subscription.getName())
                .cost(subscription.getCost())
                .discount(subscription.getDiscount())
                .build();
        return subscriptionRepository.createSubscription(entity);
    }

    @Override
    public long updateSubscription(long id, SubscriptionRequestDTO subscription) throws SubscriptionNotFoundException {
        Subscription entity = subscriptionRepository.findSubscriptionById(id);
        if (entity == null) {
            throw new SubscriptionNotFoundException(id);
        }

        entity.setName(subscription.getName());
        entity.setCost(subscription.getCost());
        entity.setDiscount(subscription.getDiscount());
        return subscriptionRepository.updateSubscription(id, entity);
    }

    @Override
    public long deleteSubscription(long id) throws SubscriptionNotFoundException {
        Subscription entity = subscriptionRepository.findSubscriptionById(id);
        if (entity == null) {
            throw new SubscriptionNotFoundException(id);
        }
        return subscriptionRepository.deleteSubscription(id);
    }
}

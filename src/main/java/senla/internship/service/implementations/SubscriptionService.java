package senla.internship.service.implementations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import senla.internship.dto.request.SubscriptionRequestDTO;
import senla.internship.dto.response.SubscriptionResponseDTO;
import senla.internship.dto.response.UserSubscriptionResponseDTO;
import senla.internship.entity.Subscription;
import senla.internship.exception.EntityNotFoundException;
import senla.internship.mapper.SubscriptionMapper;
import senla.internship.repository.interfaces.ISubscriptionRepository;
import senla.internship.service.interfaces.ISubscriptionService;
import senla.internship.service.interfaces.IUserSubscriptionService;

import java.util.List;

@Service
public class SubscriptionService implements ISubscriptionService {
    private final ISubscriptionRepository subscriptionRepository;
    private final IUserSubscriptionService userSubscriptionService;
    private final SubscriptionMapper subscriptionMapper;

    @Autowired
    public SubscriptionService(ISubscriptionRepository subscriptionRepository,
                               IUserSubscriptionService userSubscriptionService,
                               SubscriptionMapper subscriptionMapper) {
        this.subscriptionRepository = subscriptionRepository;
        this.userSubscriptionService = userSubscriptionService;
        this.subscriptionMapper = subscriptionMapper;
    }

    @Override
    public SubscriptionResponseDTO findSubscriptionById(long id) {
        return subscriptionMapper.toResponseDTO(subscriptionRepository.findSubscriptionById(id)
                .orElseThrow(() -> new EntityNotFoundException("Подписка с идентификатором " + id + " не найдена")));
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
    public long updateSubscription(long id, SubscriptionRequestDTO subscription) {
        Subscription entity = subscriptionRepository.findSubscriptionById(id)
                .orElseThrow(() -> new EntityNotFoundException("Подписка с идентификатором " + id + " не найдена"));

        entity.setName(subscription.getName());
        entity.setCost(subscription.getCost());
        entity.setDiscount(subscription.getDiscount());
        return subscriptionRepository.updateSubscription(id, entity);
    }

    @Override
    public long deleteSubscription(long id) {
        subscriptionRepository.findSubscriptionById(id)
                .orElseThrow(() -> new EntityNotFoundException("Подписка с идентификатором " + id + " не найдена"));

        for (UserSubscriptionResponseDTO userSubscription : userSubscriptionService.findAllUserSubscriptions()) {
            if (userSubscription.getSubscriptionResponseDTO().getId() == id) {
                userSubscriptionService.deleteUserSubscription(userSubscription.getId());
            }
        }

        return subscriptionRepository.deleteSubscription(id);
    }
}

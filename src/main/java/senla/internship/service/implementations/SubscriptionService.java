package senla.internship.service.implementations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import senla.internship.entity.Subscription;
import senla.internship.exception.EntityNotFoundException;
import senla.internship.mapper.SubscriptionMapper;
import senla.internship.model.input.SubscriptionInputDTO;
import senla.internship.model.output.SubscriptionOutputDTO;
import senla.internship.model.output.UserSubscriptionOutputDTO;
import senla.internship.dao.interfaces.ISubscriptionDAO;
import senla.internship.service.interfaces.ISubscriptionService;
import senla.internship.service.interfaces.IUserSubscriptionService;

import java.util.List;

@Service
public class SubscriptionService implements ISubscriptionService {
    private final ISubscriptionDAO subscriptionDAO;
    private final IUserSubscriptionService userSubscriptionService;
    private final SubscriptionMapper subscriptionMapper;

    @Autowired
    public SubscriptionService(ISubscriptionDAO subscriptionDAO,
                               IUserSubscriptionService userSubscriptionService,
                               SubscriptionMapper subscriptionMapper) {
        this.subscriptionDAO = subscriptionDAO;
        this.userSubscriptionService = userSubscriptionService;
        this.subscriptionMapper = subscriptionMapper;
    }

    @Override
    public SubscriptionOutputDTO findSubscriptionById(long id) {
        return subscriptionMapper.toOutputDTO(subscriptionDAO.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Подписка с идентификатором " + id + " не найдена")));
    }

    @Override
    public List<SubscriptionOutputDTO> findAllSubscriptions() {
        return subscriptionDAO.findAll()
                .stream()
                .map(subscriptionMapper::toOutputDTO)
                .toList();
    }

    @Override
    @Transactional
    public long createSubscription(SubscriptionInputDTO subscription) {
        return subscriptionDAO.create(subscriptionMapper.toEntity(subscription));
    }

    @Override
    @Transactional
    public long updateSubscription(long id, SubscriptionInputDTO subscription) {
        Subscription entity = subscriptionDAO.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Подписка с идентификатором " + id + " не найдена"));

        entity.setName(subscription.name());
        entity.setCost(subscription.cost());
        entity.setDiscount(subscription.discount());
        return subscriptionDAO.update(id, entity);
    }

    @Override
    @Transactional
    public long deleteSubscription(long id) {
        Subscription subscription = subscriptionDAO.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Подписка с идентификатором " + id + " не найдена"));

        for (UserSubscriptionOutputDTO userSubscription : userSubscriptionService.findAllUserSubscriptions()) {
            if (userSubscription.subscriptionResponseDTO().id() == id) {
                userSubscriptionService.deleteUserSubscription(userSubscription.id());
            }
        }

        return subscriptionDAO.delete(subscription);
    }
}

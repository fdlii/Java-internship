package senla.internship.service.implementations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import senla.internship.entity.AppUser;
import senla.internship.entity.Subscription;
import senla.internship.entity.UserSubscription;
import senla.internship.exception.EntityNotFoundException;
import senla.internship.mapper.UserSubscriptionMapper;
import senla.internship.model.input.CreateUserSubscriptionInputDTO;
import senla.internship.model.input.UpdateUserSubscriptionInputDTO;
import senla.internship.model.output.UserSubscriptionOutputDTO;
import senla.internship.dao.interfaces.IAppUserDAO;
import senla.internship.dao.interfaces.ISubscriptionDAO;
import senla.internship.dao.interfaces.IUserSubscriptionDAO;
import senla.internship.service.interfaces.IUserSubscriptionService;

import java.time.OffsetDateTime;
import java.util.List;

@Service
public class UserSubscriptionService implements IUserSubscriptionService {
    private final IUserSubscriptionDAO userSubscriptionDAO;
    private final ISubscriptionDAO subscriptionDAO;
    private final IAppUserDAO appUserDAO;
    private final UserSubscriptionMapper userSubscriptionMapper;

    @Autowired
    public UserSubscriptionService(IUserSubscriptionDAO userSubscriptionDAO,
                                   ISubscriptionDAO subscriptionDAO,
                                   IAppUserDAO appUserDAO,
                                   UserSubscriptionMapper userSubscriptionMapper) {
        this.userSubscriptionDAO = userSubscriptionDAO;
        this.subscriptionDAO = subscriptionDAO;
        this.appUserDAO = appUserDAO;
        this.userSubscriptionMapper = userSubscriptionMapper;
    }

    @Override
    @Transactional
    public UserSubscriptionOutputDTO findUserSubscriptionById(long id) {
        return userSubscriptionMapper.toOutputDTO(userSubscriptionDAO.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Подписка пользователя с идентификатором " + id + " не найдена")));
    }

    @Override
    @Transactional
    public List<UserSubscriptionOutputDTO> findAllUserSubscriptions() {
        return userSubscriptionDAO.findAll()
                .stream()
                .map(userSubscriptionMapper::toOutputDTO)
                .toList();
    }

    @Override
    @Transactional
    public long createUserSubscription(CreateUserSubscriptionInputDTO userSubscription) {
        AppUser appUser = appUserDAO.findById(userSubscription.appUserId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Пользователь с идентификатором " + userSubscription.appUserId() + " не найден"));

        Subscription subscription = subscriptionDAO.findById(userSubscription.subscriptionId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Подписка с идентификатором " + userSubscription.subscriptionId() + " не найдена"));

        UserSubscription entity = userSubscriptionMapper.toEntity(userSubscription, appUser, subscription);
        OffsetDateTime startsAt = OffsetDateTime.now();
        entity.setStartsAt(startsAt);
        entity.setExpiresAt(startsAt.plusMonths(userSubscription.numberOfMonth()));
        entity.setFinalCost(userSubscription.numberOfMonth() * subscription.getCost());
        entity.setFinalDiscount(subscription.getDiscount());
        return userSubscriptionDAO.create(entity);
    }

    @Override
    @Transactional
    public long updateUserSubscription(long id, UpdateUserSubscriptionInputDTO userSubscription) {
        UserSubscription entity = userSubscriptionDAO.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Подписка пользователя с идентификатором " + id + " не найдена"));

        entity.setStartsAt(userSubscription.startsAt());
        entity.setExpiresAt(userSubscription.expiresAt());
        entity.setFinalCost(userSubscription.finalCost());
        entity.setFinalDiscount(userSubscription.finalDiscount());
        return userSubscriptionDAO.update(id, entity);
    }

    @Override
    @Transactional
    public long deleteUserSubscription(long id) {
        UserSubscription userSubscription = userSubscriptionDAO.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Подписка пользователя с идентификатором " + id + " не найдена"));
        return userSubscriptionDAO.delete(userSubscription, OffsetDateTime.now());
    }
}

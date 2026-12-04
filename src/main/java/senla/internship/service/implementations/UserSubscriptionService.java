package senla.internship.service.implementations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import senla.internship.dto.request.CreateUserSubscriptionRequestDTO;
import senla.internship.dto.request.UpdateUserSubscriptionRequestDTO;
import senla.internship.dto.response.UserSubscriptionResponseDTO;
import senla.internship.entity.AppUser;
import senla.internship.entity.Subscription;
import senla.internship.entity.UserSubscription;
import senla.internship.exception.EntityNotFoundException;
import senla.internship.mapper.UserSubscriptionMapper;
import senla.internship.repository.interfaces.IAppUserRepository;
import senla.internship.repository.interfaces.ISubscriptionRepository;
import senla.internship.repository.interfaces.IUserSubscriptionRepository;
import senla.internship.service.interfaces.IUserSubscriptionService;

import java.time.ZonedDateTime;
import java.util.List;

@Service
public class UserSubscriptionService implements IUserSubscriptionService {
    private final IUserSubscriptionRepository userSubscriptionRepository;
    private final ISubscriptionRepository subscriptionRepository;
    private final IAppUserRepository appUserRepository;
    private final UserSubscriptionMapper userSubscriptionMapper;

    @Autowired
    public UserSubscriptionService(IUserSubscriptionRepository userSubscriptionRepository,
                                   ISubscriptionRepository subscriptionRepository,
                                   IAppUserRepository appUserRepository,
                                   UserSubscriptionMapper userSubscriptionMapper) {
        this.userSubscriptionRepository = userSubscriptionRepository;
        this.subscriptionRepository = subscriptionRepository;
        this.appUserRepository = appUserRepository;
        this.userSubscriptionMapper = userSubscriptionMapper;
    }

    @Override
    public UserSubscriptionResponseDTO findUserSubscriptionById(long id) {
        return userSubscriptionMapper.toResponseDTO(userSubscriptionRepository.findUserSubscriptionById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Подписка пользователя с идентификатором " + id + " не найдена")));
    }

    @Override
    public List<UserSubscriptionResponseDTO> findAllUserSubscriptions() {
        return userSubscriptionRepository.findAllUserSubscriptions()
                .stream()
                .map(userSubscriptionMapper::toResponseDTO)
                .toList();
    }

    @Override
    public long createUserSubscription(CreateUserSubscriptionRequestDTO userSubscription) {
        AppUser appUser = appUserRepository.findAppUserById(userSubscription.getAppUserId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Пользователь с идентификатором " + userSubscription.getAppUserId() + " не найден"));

        Subscription subscription = subscriptionRepository.findSubscriptionById(userSubscription.getSubscriptionId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Подписка с идентификатором " + userSubscription.getSubscriptionId() + " не найдена"));

        UserSubscription entity = UserSubscription.builder()
                .appUser(appUser)
                .subscription(subscription)
                .startsAt(ZonedDateTime.now())
                .expiresAt(ZonedDateTime.now().plusMonths(userSubscription.getNumberOfMonth()))
                .finalCost(userSubscription.getNumberOfMonth() * subscription.getCost())
                .finalDiscount(subscription.getDiscount())
                .build();
        return userSubscriptionRepository.createUserSubscription(entity);
    }

    @Override
    public long updateUserSubscription(long id, UpdateUserSubscriptionRequestDTO userSubscription) {
        UserSubscription entity = userSubscriptionRepository.findUserSubscriptionById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Подписка пользователя с идентификатором " + id + " не найдена"));

        entity.setStartsAt(userSubscription.getStartsAt());
        entity.setExpiresAt(userSubscription.getExpiresAt());
        entity.setFinalCost(userSubscription.getFinalCost());
        entity.setFinalDiscount(userSubscription.getFinalDiscount());
        return userSubscriptionRepository.updateUserSubscription(id, entity);
    }

    @Override
    public long deleteUserSubscription(long id) {
        userSubscriptionRepository.findUserSubscriptionById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Подписка пользователя с идентификатором " + id + " не найдена"));
        return userSubscriptionRepository.deleteUserSubscription(id);
    }
}
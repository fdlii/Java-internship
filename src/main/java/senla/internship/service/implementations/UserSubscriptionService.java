package senla.internship.service.implementations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import senla.internship.dto.request.UserSubscriptionRequestDTO;
import senla.internship.dto.response.UserSubscriptionResponseDTO;
import senla.internship.repository.interfaces.IAppUserRepository;
import senla.internship.repository.interfaces.IUserSubscriptionRepository;
import senla.internship.service.interfaces.IUserSubscriptionService;

import java.util.List;

@Service
public class UserSubscriptionService implements IUserSubscriptionService {
    private final IUserSubscriptionRepository userSubscriptionRepository;
    private final IUserSubscriptionRepository subscriptionRepository;
    private final IAppUserRepository appUserRepository;

    @Autowired
    public UserSubscriptionService(IUserSubscriptionRepository userSubscriptionRepository, IUserSubscriptionRepository subscriptionRepository, IAppUserRepository appUserRepository) {
        this.userSubscriptionRepository = userSubscriptionRepository;
        this.subscriptionRepository = subscriptionRepository;
        this.appUserRepository = appUserRepository;
    }

    @Override
    public UserSubscriptionResponseDTO findUserSubscriptionById(long id) {
        return null;
    }

    @Override
    public List<UserSubscriptionResponseDTO> findAllUserSubscriptions() {
        return List.of();
    }

    @Override
    public long createUserSubscription(UserSubscriptionRequestDTO userSubscription) {
        return 0;
    }

    @Override
    public long updateUserSubscription(long id, UserSubscriptionRequestDTO userSubscription) {
        return 0;
    }

    @Override
    public long deleteUserSubscription(long id) {
        return 0;
    }
}

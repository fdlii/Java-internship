package senla.internship.mapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import senla.internship.dto.response.UserSubscriptionResponseDTO;
import senla.internship.entity.UserSubscription;

@Component
public class UserSubscriptionMapper {
    private final AppUserMapper appUserMapper;
    private final SubscriptionMapper subscriptionMapper;

    @Autowired
    public UserSubscriptionMapper(AppUserMapper appUserMapper, SubscriptionMapper subscriptionMapper) {
        this.appUserMapper = appUserMapper;
        this.subscriptionMapper = subscriptionMapper;
    }

    public UserSubscriptionResponseDTO toResponseDTO(UserSubscription userSubscription) {
        if (userSubscription == null) {
            return null;
        }
        return UserSubscriptionResponseDTO.builder()
                .id(userSubscription.getId())
                .appUserResponseDTO(appUserMapper.toResponseDTO(userSubscription.getAppUser()))
                .subscriptionResponseDTO(subscriptionMapper.toResponseDTO(userSubscription.getSubscription()))
                .startsAt(userSubscription.getStartsAt())
                .expiresAt(userSubscription.getExpiresAt())
                .finalCost(userSubscription.getFinalCost())
                .finalDiscount(userSubscription.getFinalDiscount())
                .build();
    }
}

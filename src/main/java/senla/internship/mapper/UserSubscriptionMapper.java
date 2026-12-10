package senla.internship.mapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import senla.internship.dto.request.CreateUserSubscriptionRequest;
import senla.internship.dto.request.UpdateUserSubscriptionRequest;
import senla.internship.dto.response.UserSubscriptionResponse;
import senla.internship.entity.AppUser;
import senla.internship.entity.Subscription;
import senla.internship.entity.UserSubscription;
import senla.internship.model.input.CreateUserSubscriptionInputDTO;
import senla.internship.model.input.UpdateUserSubscriptionInputDTO;
import senla.internship.model.output.UserSubscriptionOutputDTO;

@Component
public class UserSubscriptionMapper {
    private final AppUserMapper appUserMapper;
    private final SubscriptionMapper subscriptionMapper;

    @Autowired
    public UserSubscriptionMapper(AppUserMapper appUserMapper, SubscriptionMapper subscriptionMapper) {
        this.appUserMapper = appUserMapper;
        this.subscriptionMapper = subscriptionMapper;
    }

    public CreateUserSubscriptionInputDTO toInputDTO(CreateUserSubscriptionRequest request) {
        return new CreateUserSubscriptionInputDTO(request.appUserId(), request.subscriptionId(),
                request.numberOfMonth());
    }

    public UpdateUserSubscriptionInputDTO toInputDTO(UpdateUserSubscriptionRequest request) {
        return new UpdateUserSubscriptionInputDTO(request.startsAt(), request.expiresAt(),
                request.finalCost(), request.finalDiscount());
    }

    public UserSubscription toEntity(CreateUserSubscriptionInputDTO input, AppUser appUser,
                                     Subscription subscription) {
        return new UserSubscription(0, null, null, null, appUser, subscription, null, null, 0.0, 0.0);
    }

    public UserSubscriptionOutputDTO toOutputDTO(UserSubscription entity) {
        if (entity == null) {
            return null;
        }
        return new UserSubscriptionOutputDTO(entity.getId(),
                appUserMapper.toOutputDTO(entity.getAppUser()),
                subscriptionMapper.toOutputDTO(entity.getSubscription()),
                entity.getStartsAt(), entity.getExpiresAt(), entity.getFinalCost(), entity.getFinalDiscount());
    }

    public UserSubscriptionResponse toResponse(UserSubscriptionOutputDTO output) {
        if (output == null) {
            return null;
        }
        return new UserSubscriptionResponse(output.id(),
                appUserMapper.toResponse(output.appUserResponseDTO()),
                subscriptionMapper.toResponse(output.subscriptionResponseDTO()),
                output.startsAt(), output.expiresAt(), output.finalCost(), output.finalDiscount());
    }
}

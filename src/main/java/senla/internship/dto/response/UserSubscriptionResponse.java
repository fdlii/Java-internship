package senla.internship.dto.response;

import java.time.ZonedDateTime;

public record UserSubscriptionResponse(long id, AppUserResponse appUserResponseDTO,
                                       SubscriptionResponse subscriptionResponseDTO, ZonedDateTime startsAt,
                                       ZonedDateTime expiresAt, double finalCost, double finalDiscount) {
}

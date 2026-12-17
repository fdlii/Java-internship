package senla.internship.dto.response;

import java.time.OffsetDateTime;
import java.time.ZonedDateTime;

public record UserSubscriptionResponse(long id, AppUserResponse appUserResponseDTO,
                                       SubscriptionResponse subscriptionResponseDTO, OffsetDateTime startsAt,
                                       OffsetDateTime expiresAt, double finalCost, double finalDiscount) {
}

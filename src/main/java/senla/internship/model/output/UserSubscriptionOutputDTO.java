package senla.internship.model.output;

import java.time.ZonedDateTime;

public record UserSubscriptionOutputDTO(long id, AppUserOutputDTO appUserResponseDTO,
                                        SubscriptionOutputDTO subscriptionResponseDTO, ZonedDateTime startsAt,
                                        ZonedDateTime expiresAt, double finalCost, double finalDiscount) {
}

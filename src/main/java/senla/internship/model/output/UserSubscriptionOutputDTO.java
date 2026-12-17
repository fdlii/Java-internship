package senla.internship.model.output;

import java.time.OffsetDateTime;
import java.time.ZonedDateTime;

public record UserSubscriptionOutputDTO(long id, AppUserOutputDTO appUserResponseDTO,
                                        SubscriptionOutputDTO subscriptionResponseDTO, OffsetDateTime startsAt,
                                        OffsetDateTime expiresAt, double finalCost, double finalDiscount) {
}

package senla.internship.model.input;

import java.time.OffsetDateTime;
import java.time.ZonedDateTime;

public record UpdateUserSubscriptionInputDTO(OffsetDateTime startsAt, OffsetDateTime expiresAt,
                                             double finalCost, double finalDiscount) {
}

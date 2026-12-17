package senla.internship.dto.request;

import java.time.OffsetDateTime;
import java.time.ZonedDateTime;

public record UpdateUserSubscriptionRequest(OffsetDateTime startsAt, OffsetDateTime expiresAt,
                                            double finalCost, double finalDiscount) {
}

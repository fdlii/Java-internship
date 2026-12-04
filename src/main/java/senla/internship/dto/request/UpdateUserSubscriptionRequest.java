package senla.internship.dto.request;

import java.time.ZonedDateTime;

public record UpdateUserSubscriptionRequest(ZonedDateTime startsAt, ZonedDateTime expiresAt,
                                            double finalCost, double finalDiscount) {
}

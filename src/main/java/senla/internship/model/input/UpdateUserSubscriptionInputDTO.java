package senla.internship.model.input;

import java.time.ZonedDateTime;

public record UpdateUserSubscriptionInputDTO(ZonedDateTime startsAt, ZonedDateTime expiresAt,
                                             double finalCost, double finalDiscount) {
}

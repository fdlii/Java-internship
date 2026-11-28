package senla.internship.dto.request;

import lombok.*;

import java.time.ZonedDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class UpdateUserSubscriptionRequestDTO {
    private ZonedDateTime startsAt;
    private ZonedDateTime expiresAt;
    private double finalCost;
    private double finalDiscount;
}

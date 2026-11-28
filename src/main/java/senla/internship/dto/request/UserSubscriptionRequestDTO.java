package senla.internship.dto.request;

import lombok.*;

import java.time.ZonedDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class UserSubscriptionRequestDTO {
    private long appUserId;
    private long subscriptionId;
    private ZonedDateTime startsAt;
    private ZonedDateTime expiresAt;
    private double finalCost;
}
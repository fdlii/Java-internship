package senla.internship.dto.response;

import lombok.*;

import java.time.ZonedDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class UserSubscriptionResponseDTO {
    private long id;
    private AppUserResponseDTO appUserResponseDTO;
    private SubscriptionResponseDTO subscriptionResponseDTO;
    private ZonedDateTime startsAt;
    private ZonedDateTime expiresAt;
    private double finalCost;
    private double finalDiscount;
}

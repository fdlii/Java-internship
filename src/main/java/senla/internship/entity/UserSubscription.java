package senla.internship.entity;

import lombok.*;

import java.time.ZonedDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class UserSubscription {
    private long id;
    private AppUser appUser;
    private Subscription subscription;
    private ZonedDateTime startsAt;
    private ZonedDateTime expiresAt;
    private double finalCost;
    private double finalDiscount;
    private ZonedDateTime createdAt;
    private ZonedDateTime updatedAt;
    private ZonedDateTime deletedAt;
}

package senla.internship.entity;

import lombok.*;

import java.time.OffsetDateTime;
import java.time.ZonedDateTime;

@NoArgsConstructor
@Getter
@Setter
public class UserSubscription extends Entity {
    private AppUser appUser;
    private Subscription subscription;
    private OffsetDateTime startsAt;
    private OffsetDateTime expiresAt;
    private double finalCost;
    private double finalDiscount;

    public UserSubscription(long id, OffsetDateTime createdAt, OffsetDateTime updatedAt,
                            OffsetDateTime deletedAt, AppUser appUser,
                            Subscription subscription, OffsetDateTime startsAt,
                            OffsetDateTime expiresAt, double finalCost, double finalDiscount) {
        super(id, createdAt, updatedAt, deletedAt);
        this.appUser = appUser;
        this.subscription = subscription;
        this.startsAt = startsAt;
        this.expiresAt = expiresAt;
        this.finalCost = finalCost;
        this.finalDiscount = finalDiscount;
    }
}

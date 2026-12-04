package senla.internship.entity;

import lombok.*;

import java.time.ZonedDateTime;

@NoArgsConstructor
@Getter
@Setter
public class UserSubscription extends Entity {
    private AppUser appUser;
    private Subscription subscription;
    private ZonedDateTime startsAt;
    private ZonedDateTime expiresAt;
    private double finalCost;
    private double finalDiscount;

    public UserSubscription(long id, ZonedDateTime createdAt, ZonedDateTime updatedAt,
                            ZonedDateTime deletedAt, AppUser appUser,
                            Subscription subscription, ZonedDateTime startsAt,
                            ZonedDateTime expiresAt, double finalCost, double finalDiscount) {
        super(id, createdAt, updatedAt, deletedAt);
        this.appUser = appUser;
        this.subscription = subscription;
        this.startsAt = startsAt;
        this.expiresAt = expiresAt;
        this.finalCost = finalCost;
        this.finalDiscount = finalDiscount;
    }
}

package senla.internship.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;

@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "user_subscription")
@NamedEntityGraph(
        name = "Booking.withRefs",
        attributeNodes = {
                @NamedAttributeNode(value = "subscription"),
                @NamedAttributeNode(value = "appUser")
        }
)
public class UserSubscription extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private AppUser appUser;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "subscription_id")
    private Subscription subscription;

    @Column(name = "starts_at")
    private OffsetDateTime startsAt;

    @Column(name = "expires_at")
    private OffsetDateTime expiresAt;

    @Column(name = "final_cost")
    private double finalCost;

    @Column(name = "final_discount")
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

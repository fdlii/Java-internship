package senla.internship.entity;

import lombok.*;

import java.time.OffsetDateTime;
import java.time.ZonedDateTime;

@NoArgsConstructor
@Getter
@Setter
public class Subscription extends Entity {
    private String name;
    private double cost;
    private double discount;

    public Subscription(long id, OffsetDateTime createdAt, OffsetDateTime updatedAt,
                        OffsetDateTime deletedAt, String name, double cost, double discount) {
        super(id, createdAt, updatedAt, deletedAt);
        this.name = name;
        this.cost = cost;
        this.discount = discount;
    }
}

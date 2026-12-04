package senla.internship.entity;

import lombok.*;

import java.time.ZonedDateTime;

@NoArgsConstructor
@Getter
@Setter
public class Subscription extends Entity {
    private String name;
    private double cost;
    private double discount;

    public Subscription(long id, ZonedDateTime createdAt, ZonedDateTime updatedAt,
                        ZonedDateTime deletedAt, String name, double cost, double discount) {
        super(id, createdAt, updatedAt, deletedAt);
        this.name = name;
        this.cost = cost;
        this.discount = discount;
    }
}

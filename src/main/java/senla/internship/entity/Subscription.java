package senla.internship.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

import java.time.OffsetDateTime;

@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "subscription")
public class Subscription extends BaseEntity {

    @Column(name = "name")
    private String name;

    @Column(name = "cost")
    private double cost;

    @Column(name = "discount")
    private double discount;

    public Subscription(long id, OffsetDateTime createdAt, OffsetDateTime updatedAt,
                        OffsetDateTime deletedAt, String name, double cost, double discount) {
        super(id, createdAt, updatedAt, deletedAt);
        this.name = name;
        this.cost = cost;
        this.discount = discount;
    }
}
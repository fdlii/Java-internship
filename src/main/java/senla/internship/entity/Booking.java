package senla.internship.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;

@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "booking")
public class Booking extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private AppUser appUser;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "room_id")
    private Room room;

    @Column(name = "start_at")
    private OffsetDateTime startAt;

    @Column(name = "end_at")
    private OffsetDateTime endAt;

    @Column(name = "status")
    @Enumerated(value = EnumType.STRING)
    private BookingStatus status;

    @Column(name = "capacity")
    private short capacity;

    @Column(name = "final_cost")
    private double finalCost;

    public Booking(long id, OffsetDateTime createdAt, OffsetDateTime updatedAt,
                   OffsetDateTime deletedAt, AppUser appUser, Room room,
                   OffsetDateTime startAt, OffsetDateTime endAt, BookingStatus status,
                   short capacity, double finalCost) {
        super(id, createdAt, updatedAt, deletedAt);
        this.appUser = appUser;
        this.room = room;
        this.startAt = startAt;
        this.endAt = endAt;
        this.status = status;
        this.capacity = capacity;
        this.finalCost = finalCost;
    }
}

package senla.internship.entity;

import lombok.*;

import java.time.OffsetDateTime;
import java.time.ZonedDateTime;

@NoArgsConstructor
@Getter
@Setter
public class Booking extends Entity {
    private AppUser appUser;
    private Room room;
    private OffsetDateTime startAt;
    private OffsetDateTime endAt;
    private BookingStatus status;
    private short capacity;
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

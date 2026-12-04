package senla.internship.entity;

import lombok.*;

import java.time.ZonedDateTime;

@NoArgsConstructor
@Getter
@Setter
public class Booking extends Entity {
    private AppUser appUser;
    private Room room;
    private ZonedDateTime startAt;
    private ZonedDateTime endAt;
    private BookingStatus status;
    private short capacity;
    private double finalCost;

    public Booking(long id, ZonedDateTime createdAt, ZonedDateTime updatedAt,
                   ZonedDateTime deletedAt, AppUser appUser, Room room,
                   ZonedDateTime startAt, ZonedDateTime endAt, BookingStatus status,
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

package senla.internship.entity;

import lombok.*;

import java.time.ZonedDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Booking {
    private long id;
    private AppUser appUser;
    private Room room;
    private ZonedDateTime startAt;
    private ZonedDateTime endAt;
    private BookingStatus status;
    private short capacity;
    private double finalCost;
    private ZonedDateTime createdAt;
    private ZonedDateTime updatedAt;
    private ZonedDateTime deletedAt;
}

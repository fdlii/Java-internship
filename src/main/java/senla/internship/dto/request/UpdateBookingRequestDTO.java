package senla.internship.dto.request;

import lombok.*;
import senla.internship.entity.BookingStatus;

import java.time.ZonedDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class UpdateBookingRequestDTO {
    private ZonedDateTime startAt;
    private ZonedDateTime endAt;
    private BookingStatus status;
    private short capacity;
    private double finalCost;
}

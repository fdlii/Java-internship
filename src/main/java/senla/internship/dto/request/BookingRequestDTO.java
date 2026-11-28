package senla.internship.dto.request;

import lombok.*;

import java.time.ZonedDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class BookingRequestDTO {
    private long appUserId;
    private long roomId;
    private ZonedDateTime startAt;
    private ZonedDateTime endAt;
    private String status;
    private short capacity;
    private double finalCost;
}

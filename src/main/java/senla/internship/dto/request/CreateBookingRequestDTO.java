package senla.internship.dto.request;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class CreateBookingRequestDTO {
    private long appUserId;
    private long roomId;
    private short numberOfHours;
    private short capacity;
}

package senla.internship.dto.response;

import lombok.*;

import java.time.ZonedDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class BookingResponseDTO {
    private long id;
    private AppUserResponseDTO appUserResponseDTO;
    private RoomResponseDTO roomResponseDTO;
    private ZonedDateTime startAt;
    private ZonedDateTime endAt;
    private String status;
    private short capacity;
    private double finalCost;
}
package senla.internship.dto.response;

import lombok.*;

import java.time.LocalTime;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class RoomResponseDTO {
    private long id;
    private String code;
    private String name;
    private short floor;
    private short capacity;
    private short bufferMinutes;
    private LocalTime opensAt;
    private LocalTime closesAt;
    private String type;
    private double hoursSeatCost;
    private List<String> equipment;
}

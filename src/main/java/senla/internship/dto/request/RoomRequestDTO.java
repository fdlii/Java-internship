package senla.internship.dto.request;

import lombok.*;
import senla.internship.entity.RoomType;

import java.time.LocalTime;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class RoomRequestDTO {
    private String code;
    private String name;
    private short floor;
    private short capacity;
    private short bufferMinutes;
    private LocalTime opensAt;
    private LocalTime closesAt;
    private RoomType type;
    private double hoursSeatCost;
    private List<String> equipment;
}

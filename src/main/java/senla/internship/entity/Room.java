package senla.internship.entity;

import lombok.*;

import java.time.LocalTime;
import java.time.ZonedDateTime;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Room {
    private long id;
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
    private ZonedDateTime createdAt;
    private ZonedDateTime updatedAt;
    private ZonedDateTime deletedAt;
}

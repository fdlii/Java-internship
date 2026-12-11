package senla.internship.entity;

import lombok.*;

import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.ZonedDateTime;
import java.util.List;

@NoArgsConstructor
@Getter
@Setter
public class Room extends Entity {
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

    public Room(long id, OffsetDateTime createdAt, OffsetDateTime updatedAt,
                OffsetDateTime deletedAt, String code, String name,
                short floor, short capacity, short bufferMinutes,
                LocalTime opensAt, LocalTime closesAt, RoomType type,
                double hoursSeatCost, List<String> equipment) {
        super(id, createdAt, updatedAt, deletedAt);
        this.code = code;
        this.name = name;
        this.floor = floor;
        this.capacity = capacity;
        this.bufferMinutes = bufferMinutes;
        this.opensAt = opensAt;
        this.closesAt = closesAt;
        this.type = type;
        this.hoursSeatCost = hoursSeatCost;
        this.equipment = equipment;
    }
}

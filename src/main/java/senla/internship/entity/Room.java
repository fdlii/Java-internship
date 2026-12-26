package senla.internship.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.util.List;

@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "room")
public class Room extends BaseEntity {

    @Column(name = "code")
    private String code;

    @Column(name = "name")
    private String name;

    @Column(name = "floor")
    private short floor;

    @Column(name = "capacity")
    private short capacity;

    @Column(name = "buffer_minutes")
    private short bufferMinutes;

    @Column(name = "opens_at")
    private LocalTime opensAt;

    @Column(name = "closes_at")
    private LocalTime closesAt;

    @Column(name = "type")
    @Enumerated(value = EnumType.STRING)
    private RoomType type;

    @Column(name = "hours_seat_cost")
    private double hoursSeatCost;

    @Column(name = "equipment")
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

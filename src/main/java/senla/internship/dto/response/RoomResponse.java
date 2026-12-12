package senla.internship.dto.response;

import senla.internship.entity.RoomType;

import java.time.LocalTime;
import java.util.List;

public record RoomResponse(long id, String code, String name, short floor, short capacity, short bufferMinutes,
                           LocalTime opensAt, LocalTime closesAt, RoomType type, double hoursSeatCost,
                           List<String> equipment) {
}

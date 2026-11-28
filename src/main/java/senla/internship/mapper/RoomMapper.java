package senla.internship.mapper;

import org.springframework.stereotype.Component;
import senla.internship.dto.response.RoomResponseDTO;
import senla.internship.entity.Room;

@Component
public class RoomMapper {
    public RoomResponseDTO toResponseDTO(Room room) {
        if (room == null) {
            return null;
        }
        return RoomResponseDTO.builder()
                .id(room.getId())
                .code(room.getCode())
                .name(room.getName())
                .floor(room.getFloor())
                .capacity(room.getCapacity())
                .bufferMinutes(room.getBufferMinutes())
                .opensAt(room.getOpensAt())
                .closesAt(room.getClosesAt())
                .type(room.getType())
                .hoursSeatCost(room.getHoursSeatCost())
                .equipment(room.getEquipment())
                .build();
    }
}

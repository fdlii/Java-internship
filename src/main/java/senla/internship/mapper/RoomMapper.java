package senla.internship.mapper;

import org.springframework.stereotype.Component;
import senla.internship.dto.request.RoomRequest;
import senla.internship.dto.response.RoomResponse;
import senla.internship.entity.Room;
import senla.internship.model.input.RoomInputDTO;
import senla.internship.model.output.RoomOutputDTO;

@Component
public class RoomMapper {
    public RoomInputDTO toInputDTO(RoomRequest request) {
        return new RoomInputDTO(request.code(), request.name(), request.floor(), request.capacity(),
                request.bufferMinutes(), request.opensAt(), request.closesAt(), request.type(),
                request.hoursSeatCost(), request.equipment());
    }

    public Room toEntity(RoomInputDTO input) {
        return new Room(0, null, null, null, input.code(), input.name(), input.floor(), input.capacity(),
                input.bufferMinutes(), input.opensAt(), input.closesAt(), input.type(),
                input.hoursSeatCost(), input.equipment());
    }

    public RoomOutputDTO toOutputDTO(Room entity) {
        if (entity == null) {
            return null;
        }
        return new RoomOutputDTO(entity.getId(), entity.getCode(), entity.getName(), entity.getFloor(),
                entity.getCapacity(), entity.getBufferMinutes(), entity.getOpensAt(), entity.getClosesAt(),
                entity.getType(), entity.getHoursSeatCost(), entity.getEquipment());
    }

    public RoomResponse toResponse(RoomOutputDTO output) {
        if (output == null) {
            return null;
        }
        return new RoomResponse(output.id(), output.code(), output.name(), output.floor(), output.capacity(),
                output.bufferMinutes(), output.opensAt(), output.closesAt(), output.type(),
                output.hoursSeatCost(), output.equipment());
    }
}

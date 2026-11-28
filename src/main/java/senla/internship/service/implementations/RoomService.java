package senla.internship.service.implementations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import senla.internship.dto.request.RoomRequestDTO;
import senla.internship.dto.response.RoomResponseDTO;
import senla.internship.entity.Room;
import senla.internship.exception.RoomNotFoundException;
import senla.internship.mapper.RoomMapper;
import senla.internship.repository.interfaces.IRoomRepository;
import senla.internship.service.interfaces.IRoomService;

import java.util.List;

@Service
public class RoomService implements IRoomService {
    private final IRoomRepository roomRepository;
    private final RoomMapper roomMapper;

    @Autowired
    public RoomService(IRoomRepository roomRepository, RoomMapper roomMapper) {
        this.roomRepository = roomRepository;
        this.roomMapper = roomMapper;
    }

    @Override
    public RoomResponseDTO findRoomById(long id) throws RoomNotFoundException {
        Room room = roomRepository.findRoomById(id);
        if (room == null) {
            throw new RoomNotFoundException(id);
        }
        return roomMapper.toResponseDTO(room);
    }

    @Override
    public List<RoomResponseDTO> findAllRooms() {
        return roomRepository.findAllRooms()
                .stream()
                .map(roomMapper::toResponseDTO)
                .toList();
    }

    @Override
    public long createRoom(RoomRequestDTO room) {
        Room entity = Room.builder()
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
        return roomRepository.createRoom(entity);
    }

    @Override
    public long updateRoom(long id, RoomRequestDTO room) throws RoomNotFoundException {
        Room entity = roomRepository.findRoomById(id);
        if (entity == null) {
            throw new RoomNotFoundException(id);
        }

        entity.setCode(room.getCode());
        entity.setName(room.getName());
        entity.setFloor(room.getFloor());
        entity.setCapacity(room.getCapacity());
        entity.setBufferMinutes(room.getBufferMinutes());
        entity.setOpensAt(room.getOpensAt());
        entity.setClosesAt(room.getClosesAt());
        entity.setType(room.getType());
        entity.setHoursSeatCost(room.getHoursSeatCost());
        entity.setEquipment(room.getEquipment());
        return roomRepository.updateRoom(id, entity);
    }

    @Override
    public long deleteRoom(long id) throws RoomNotFoundException {
        Room entity = roomRepository.findRoomById(id);
        if (entity == null) {
            throw new RoomNotFoundException(id);
        }
        return roomRepository.deleteRoom(id);
    }
}

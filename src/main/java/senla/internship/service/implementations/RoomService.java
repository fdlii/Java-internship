package senla.internship.service.implementations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import senla.internship.dto.request.RoomRequestDTO;
import senla.internship.dto.response.RoomResponseDTO;
import senla.internship.repository.interfaces.IRoomRepository;
import senla.internship.service.interfaces.IRoomService;

import java.util.List;

@Service
public class RoomService implements IRoomService {
    private final IRoomRepository roomRepository;

    @Autowired
    public RoomService(IRoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    @Override
    public RoomResponseDTO findRoomById(long id) {
        return null;
    }

    @Override
    public List<RoomResponseDTO> findAllRooms() {
        return List.of();
    }

    @Override
    public long createRoom(RoomRequestDTO room) {
        return 0;
    }

    @Override
    public long updateRoom(long id, RoomRequestDTO room) {
        return 0;
    }

    @Override
    public long deleteRoom(long id) {
        return 0;
    }
}

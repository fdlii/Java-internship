package senla.internship.service.interfaces;

import senla.internship.dto.request.RoomRequestDTO;
import senla.internship.dto.response.RoomResponseDTO;

import java.util.List;

public interface IRoomService {
    RoomResponseDTO findRoomById(long id);
    List<RoomResponseDTO> findAllRooms();
    long createRoom(RoomRequestDTO room);
    long updateRoom(long id, RoomRequestDTO room);
    long deleteRoom(long id);
}


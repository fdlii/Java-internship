package senla.internship.service.interfaces;

import senla.internship.dto.request.RoomRequestDTO;
import senla.internship.dto.response.RoomResponseDTO;
import senla.internship.exception.RoomNotFoundException;

import java.util.List;

public interface IRoomService {
    RoomResponseDTO findRoomById(long id) throws RoomNotFoundException;
    List<RoomResponseDTO> findAllRooms();
    long createRoom(RoomRequestDTO room);
    long updateRoom(long id, RoomRequestDTO room) throws RoomNotFoundException;
    long deleteRoom(long id) throws RoomNotFoundException;
}


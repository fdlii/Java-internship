package senla.internship.service.interfaces;

import senla.internship.model.input.RoomInputDTO;
import senla.internship.model.output.RoomOutputDTO;

import java.util.List;

public interface IRoomService {
    RoomOutputDTO findRoomById(long id);
    List<RoomOutputDTO> findAllRooms();
    long createRoom(RoomInputDTO room);
    long updateRoom(long id, RoomInputDTO room);
    long deleteRoom(long id);
}

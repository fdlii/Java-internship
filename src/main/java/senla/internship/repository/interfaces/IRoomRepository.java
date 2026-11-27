package senla.internship.repository.interfaces;

import senla.internship.entity.Room;

import java.util.List;

public interface IRoomRepository {
    Room findRoomById(long id);
    List<Room> findAllRooms();
    long createRoom(Room room);
    long updateRoom(long id, Room room);
    long deleteRoom(long id);
}

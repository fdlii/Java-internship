package senla.internship.repository.implementations;

import org.springframework.stereotype.Repository;
import senla.internship.entity.Room;
import senla.internship.repository.interfaces.IRoomRepository;

import java.time.ZonedDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class RoomRepository implements IRoomRepository {
    private static Map<Long, Room> roomDB = new HashMap<>();
    private static AtomicLong counter = new AtomicLong(0);

    @Override
    public Room findRoomById(long id) {
        Room room = roomDB.get(id);
        if (room == null || room.getDeletedAt() != null) {
            return null;
        }
        return room;
    }

    @Override
    public List<Room> findAllRooms() {
        return roomDB.values()
                .stream()
                .filter(r -> r.getDeletedAt() == null)
                .toList();
    }

    @Override
    public long createRoom(Room room) {
        long id = counter.getAndIncrement();
        room.setId(id);
        roomDB.put(id, room);
        return id;
    }

    @Override
    public long updateRoom(long id, Room room) {
        room.setId(id);
        roomDB.put(id, room);
        return id;
    }

    @Override
    public long deleteRoom(long id) {
        roomDB.get(id).setDeletedAt(ZonedDateTime.now());
        return id;
    }
}

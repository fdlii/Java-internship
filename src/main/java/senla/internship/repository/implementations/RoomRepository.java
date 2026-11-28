package senla.internship.repository.implementations;

import senla.internship.entity.Room;
import senla.internship.repository.interfaces.IRoomRepository;

import java.time.ZonedDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

public class RoomRepository implements IRoomRepository {
    private static Map<Long, Room> roomDB = new HashMap<>();
    private static AtomicLong counter = new AtomicLong(0);

    @Override
    public Room findRoomById(long id) {
        if (roomDB.get(id).getDeletedAt() != null) {
            return null;
        }
        return roomDB.get(id);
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
        room.setId(counter.getAndIncrement());
        roomDB.put(counter.get(), room);
        return counter.get();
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

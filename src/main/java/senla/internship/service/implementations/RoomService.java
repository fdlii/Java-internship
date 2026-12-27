package senla.internship.service.implementations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import senla.internship.entity.Room;
import senla.internship.exception.EntityNotFoundException;
import senla.internship.mapper.RoomMapper;
import senla.internship.model.input.RoomInputDTO;
import senla.internship.model.output.BookingOutputDTO;
import senla.internship.model.output.RoomOutputDTO;
import senla.internship.dao.interfaces.IRoomDAO;
import senla.internship.service.interfaces.IBookingService;
import senla.internship.service.interfaces.IRoomService;

import java.util.List;

@Service
public class RoomService implements IRoomService {
    private final IRoomDAO roomDAO;
    private final IBookingService bookingService;
    private final RoomMapper roomMapper;

    @Autowired
    public RoomService(IRoomDAO roomDAO, IBookingService bookingService, RoomMapper roomMapper) {
        this.roomDAO = roomDAO;
        this.bookingService = bookingService;
        this.roomMapper = roomMapper;
    }

    @Override
    public RoomOutputDTO findRoomById(long id) {
        return roomMapper.toOutputDTO(roomDAO.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Комната с идентификатором " + id + " не найдена")));
    }

    @Override
    public List<RoomOutputDTO> findAllRooms() {
        return roomDAO.findAll()
                .stream()
                .map(roomMapper::toOutputDTO)
                .toList();
    }

    @Override
    @Transactional
    public long createRoom(RoomInputDTO room) {
        return roomDAO.create(roomMapper.toEntity(room));
    }

    @Override
    @Transactional
    public long updateRoom(long id, RoomInputDTO room) {
        Room entity = roomDAO.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Комната с идентификатором " + id + " не найдена"));

        entity.setCode(room.code());
        entity.setName(room.name());
        entity.setFloor(room.floor());
        entity.setCapacity(room.capacity());
        entity.setBufferMinutes(room.bufferMinutes());
        entity.setOpensAt(room.opensAt());
        entity.setClosesAt(room.closesAt());
        entity.setType(room.type());
        entity.setHoursSeatCost(room.hoursSeatCost());
        entity.setEquipment(room.equipment());
        return roomDAO.update(id, entity);
    }

    @Override
    @Transactional
    public long deleteRoom(long id) {
        Room room = roomDAO.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Комната с идентификатором " + id + " не найдена"));

        for (BookingOutputDTO booking : bookingService.findAllBookings()) {
            if (booking.roomResponseDTO().id() == id) {
                bookingService.deleteBooking(booking.id());
            }
        }

        return roomDAO.delete(room);
    }
}

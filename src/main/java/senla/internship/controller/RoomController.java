package senla.internship.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import senla.internship.dto.request.RoomRequestDTO;
import senla.internship.dto.response.RoomResponseDTO;
import senla.internship.exception.EntityNotFoundException;
import senla.internship.service.interfaces.IRoomService;

import java.util.List;

@Controller
public class RoomController {
    private final IRoomService roomService;

    @Autowired
    public RoomController(IRoomService roomService) {
        this.roomService = roomService;
    }

    public RoomResponseDTO findRoomById(long id) {
        try {
            return roomService.findRoomById(id);
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    public List<RoomResponseDTO> findAllRooms() {
        return roomService.findAllRooms();
    }

    public long createRoom(RoomRequestDTO room) {
        return roomService.createRoom(room);
    }

    public long updateRoom(long id, RoomRequestDTO room) {
        try {
            return roomService.updateRoom(id, room);
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        }
        return -1;
    }

    public long deleteRoom(long id) {
        try {
            return roomService.deleteRoom(id);
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        }
        return -1;
    }
}

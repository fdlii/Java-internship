package senla.internship.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import senla.internship.dto.request.RoomRequestDTO;
import senla.internship.dto.response.RoomResponseDTO;
import senla.internship.exception.EntityNotFoundException;
import senla.internship.service.interfaces.IRoomService;

import java.util.List;

@Controller
public class RoomController {
    private final ObjectMapper objectMapper;
    private final IRoomService roomService;

    @Autowired
    public RoomController(ObjectMapper objectMapper, IRoomService roomService) {
        this.objectMapper = objectMapper;
        this.roomService = roomService;
    }

    public String findRoomById(long id) {
        try {
            return objectMapper.writeValueAsString(roomService.findRoomById(id));
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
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

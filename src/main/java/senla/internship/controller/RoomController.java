package senla.internship.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import senla.internship.dto.request.RoomRequest;
import senla.internship.dto.response.RoomResponse;
import senla.internship.mapper.RoomMapper;
import senla.internship.service.interfaces.IRoomService;

import java.util.List;

@Controller
public class RoomController {
    private final ObjectMapper objectMapper;
    private final IRoomService roomService;
    private final RoomMapper roomMapper;

    @Autowired
    public RoomController(ObjectMapper objectMapper, IRoomService roomService, RoomMapper roomMapper) {
        this.objectMapper = objectMapper;
        this.roomService = roomService;
        this.roomMapper = roomMapper;
    }

    public String findRoomById(long id) throws JsonProcessingException {
        return objectMapper.writeValueAsString(roomMapper.toResponse(roomService.findRoomById(id)));
    }

    public List<RoomResponse> findAllRooms() {
        return roomService.findAllRooms()
                .stream()
                .map(roomMapper::toResponse)
                .toList();
    }

    public long createRoom(RoomRequest room) {
        return roomService.createRoom(roomMapper.toInputDTO(room));
    }

    public long updateRoom(long id, RoomRequest room) {
        return roomService.updateRoom(id, roomMapper.toInputDTO(room));
    }

    public long deleteRoom(long id) {
        return roomService.deleteRoom(id);
    }
}

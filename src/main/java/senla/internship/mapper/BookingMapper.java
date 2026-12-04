package senla.internship.mapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import senla.internship.dto.request.CreateBookingRequest;
import senla.internship.dto.request.UpdateBookingRequest;
import senla.internship.dto.response.BookingResponse;
import senla.internship.entity.AppUser;
import senla.internship.entity.Booking;
import senla.internship.entity.Room;
import senla.internship.model.input.CreateBookingInputDTO;
import senla.internship.model.input.UpdateBookingInputDTO;
import senla.internship.model.output.BookingOutputDTO;

@Component
public class BookingMapper {
    private final AppUserMapper appUserMapper;
    private final RoomMapper roomMapper;

    @Autowired
    public BookingMapper(AppUserMapper appUserMapper, RoomMapper roomMapper) {
        this.appUserMapper = appUserMapper;
        this.roomMapper = roomMapper;
    }

    public CreateBookingInputDTO toInputDTO(CreateBookingRequest request) {
        return new CreateBookingInputDTO(request.appUserId(), request.roomId(),
                request.numberOfHours(), request.capacity());
    }

    public UpdateBookingInputDTO toInputDTO(UpdateBookingRequest request) {
        return new UpdateBookingInputDTO(request.startAt(), request.endAt(), request.status(),
                request.capacity(), request.finalCost());
    }

    public Booking toEntity(CreateBookingInputDTO input, AppUser appUser, Room room) {
        return new Booking(0, null, null, null, appUser, room, null, null, null, (short) 0, 0.0);
    }

    public BookingOutputDTO toOutputDTO(Booking entity) {
        if (entity == null) {
            return null;
        }
        return new BookingOutputDTO(entity.getId(),
                appUserMapper.toOutputDTO(entity.getAppUser()),
                roomMapper.toOutputDTO(entity.getRoom()),
                entity.getStartAt(), entity.getEndAt(), entity.getStatus(),
                entity.getCapacity(), entity.getFinalCost());
    }

    public BookingResponse toResponse(BookingOutputDTO output) {
        if (output == null) {
            return null;
        }
        return new BookingResponse(output.id(),
                appUserMapper.toResponse(output.appUserResponseDTO()),
                roomMapper.toResponse(output.roomResponseDTO()),
                output.startAt(), output.endAt(), output.status(), output.capacity(), output.finalCost());
    }
}

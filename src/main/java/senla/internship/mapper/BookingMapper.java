package senla.internship.mapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import senla.internship.dto.response.BookingResponseDTO;
import senla.internship.entity.Booking;

@Component
public class BookingMapper {
    private final AppUserMapper appUserMapper;
    private final RoomMapper roomMapper;

    @Autowired
    public BookingMapper(AppUserMapper appUserMapper, RoomMapper roomMapper) {
        this.appUserMapper = appUserMapper;
        this.roomMapper = roomMapper;
    }

    public BookingResponseDTO toResponseDTO(Booking booking) {
        if (booking == null) {
            return null;
        }
        return BookingResponseDTO.builder()
                .id(booking.getId())
                .appUserResponseDTO(appUserMapper.toResponseDTO(booking.getAppUser()))
                .roomResponseDTO(roomMapper.toResponseDTO(booking.getRoom()))
                .startAt(booking.getStartAt())
                .endAt(booking.getEndAt())
                .status(booking.getStatus())
                .capacity(booking.getCapacity())
                .finalCost(booking.getFinalCost())
                .build();
    }
}

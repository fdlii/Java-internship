package senla.internship.dto.response;

import senla.internship.entity.BookingStatus;

import java.time.ZonedDateTime;

public record BookingResponse(long id, AppUserResponse appUserResponseDTO, RoomResponse roomResponseDTO,
                              ZonedDateTime startAt, ZonedDateTime endAt, BookingStatus status,
                              short capacity, double finalCost) {
}

package senla.internship.dto.response;

import senla.internship.entity.BookingStatus;

import java.time.OffsetDateTime;
import java.time.ZonedDateTime;

public record BookingResponse(long id, AppUserResponse appUserResponseDTO, RoomResponse roomResponseDTO,
                              OffsetDateTime startAt, OffsetDateTime endAt, BookingStatus status,
                              short capacity, double finalCost) {
}

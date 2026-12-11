package senla.internship.model.output;

import senla.internship.entity.BookingStatus;

import java.time.OffsetDateTime;
import java.time.ZonedDateTime;

public record BookingOutputDTO(long id, AppUserOutputDTO appUserResponseDTO, RoomOutputDTO roomResponseDTO,
                               OffsetDateTime startAt, OffsetDateTime endAt, BookingStatus status,
                               short capacity, double finalCost) {
}

package senla.internship.model.output;

import senla.internship.entity.BookingStatus;

import java.time.ZonedDateTime;

public record BookingOutputDTO(long id, AppUserOutputDTO appUserResponseDTO, RoomOutputDTO roomResponseDTO,
                               ZonedDateTime startAt, ZonedDateTime endAt, BookingStatus status,
                               short capacity, double finalCost) {
}

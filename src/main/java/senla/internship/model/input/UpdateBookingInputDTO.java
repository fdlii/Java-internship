package senla.internship.model.input;

import senla.internship.entity.BookingStatus;

import java.time.ZonedDateTime;

public record UpdateBookingInputDTO(ZonedDateTime startAt, ZonedDateTime endAt, BookingStatus status,
                                    short capacity, double finalCost) {
}

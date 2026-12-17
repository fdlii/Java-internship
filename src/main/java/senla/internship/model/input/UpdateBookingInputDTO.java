package senla.internship.model.input;

import senla.internship.entity.BookingStatus;

import java.time.OffsetDateTime;
import java.time.ZonedDateTime;

public record UpdateBookingInputDTO(OffsetDateTime startAt, OffsetDateTime endAt, BookingStatus status,
                                    short capacity, double finalCost) {
}

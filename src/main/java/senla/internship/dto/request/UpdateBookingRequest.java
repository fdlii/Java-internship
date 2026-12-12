package senla.internship.dto.request;

import senla.internship.entity.BookingStatus;

import java.time.OffsetDateTime;
import java.time.ZonedDateTime;

public record UpdateBookingRequest(OffsetDateTime startAt, OffsetDateTime endAt, BookingStatus status,
                                   short capacity, double finalCost) {
}

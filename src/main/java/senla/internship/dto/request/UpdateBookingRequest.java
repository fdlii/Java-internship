package senla.internship.dto.request;

import senla.internship.entity.BookingStatus;

import java.time.ZonedDateTime;

public record UpdateBookingRequest(ZonedDateTime startAt, ZonedDateTime endAt, BookingStatus status,
                                   short capacity, double finalCost) {
}

package senla.internship.dto.request;

public record CreateBookingRequest(long appUserId, long roomId, short numberOfHours, short capacity) {
}

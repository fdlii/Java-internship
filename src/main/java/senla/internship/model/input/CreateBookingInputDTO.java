package senla.internship.model.input;

public record CreateBookingInputDTO(long appUserId, long roomId, short numberOfHours, short capacity) {
}

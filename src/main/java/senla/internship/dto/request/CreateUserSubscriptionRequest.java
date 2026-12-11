package senla.internship.dto.request;

public record CreateUserSubscriptionRequest(long appUserId, long subscriptionId, short numberOfMonth) {
}

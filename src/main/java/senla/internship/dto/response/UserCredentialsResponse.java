package senla.internship.dto.response;

public record UserCredentialsResponse(long id, String login, String passwordHashed, String role) {
}

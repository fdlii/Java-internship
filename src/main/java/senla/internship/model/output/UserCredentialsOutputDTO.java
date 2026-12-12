package senla.internship.model.output;

public record UserCredentialsOutputDTO(long id, String login, String passwordHashed, String role) {
}

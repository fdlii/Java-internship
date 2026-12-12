package senla.internship.dto.response;

public record AppUserResponse(long id, UserCredentialsResponse userCredentialsDTO, String firstName,
                              String middleName, String lastName, String email, String phone) {
}

package senla.internship.model.output;

public record AppUserOutputDTO(long id, UserCredentialsOutputDTO userCredentialsDTO, String firstName,
                               String middleName, String lastName, String email, String phone) {
}

package senla.internship.model.input;

public record AppUserInputDTO(long userCredentialsId, String firstName, String middleName,
                              String lastName, String email, String phone) {
}

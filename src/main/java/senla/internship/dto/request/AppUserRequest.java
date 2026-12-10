package senla.internship.dto.request;

public record AppUserRequest(long userCredentialsId, String firstName, String middleName,
                             String lastName, String email, String phone) {
}

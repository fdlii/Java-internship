package senla.internship.dto.response;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class AppUserResponseDTO {
    private long id;
    private UserCredentialsResponseDTO userCredentialsDTO;
    private String firstName;
    private String middleName;
    private String lastName;
    private String email;
    private String phone;
}

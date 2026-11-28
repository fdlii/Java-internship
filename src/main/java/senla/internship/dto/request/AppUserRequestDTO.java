package senla.internship.dto.request;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class AppUserRequestDTO {
    private long userCredentialsId;
    private String firstName;
    private String middleName;
    private String lastName;
    private String email;
    private String phone;
}
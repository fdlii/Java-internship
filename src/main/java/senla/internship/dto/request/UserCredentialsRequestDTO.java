package senla.internship.dto.request;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class UserCredentialsRequestDTO {
    private String login;
    private String password;
    private String role;
}

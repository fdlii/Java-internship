package senla.internship.dto.response;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class UserCredentialsResponseDTO {
    private long id;
    private String login;
    private String passwordHashed;
    private String role;
}

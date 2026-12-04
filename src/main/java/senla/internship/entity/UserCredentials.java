package senla.internship.entity;

import lombok.*;

import java.time.ZonedDateTime;

@NoArgsConstructor
@Getter
@Setter
public class UserCredentials extends Entity {
    private String login;
    private String passwordHashed;
    private String role;

    public UserCredentials(long id, ZonedDateTime createdAt, ZonedDateTime updatedAt,
                           ZonedDateTime deletedAt, String login,
                           String passwordHashed, String role) {
        super(id, createdAt, updatedAt, deletedAt);
        this.login = login;
        this.passwordHashed = passwordHashed;
        this.role = role;
    }
}

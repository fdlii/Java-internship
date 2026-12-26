package senla.internship.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

import java.time.OffsetDateTime;

@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "user_credentials")
public class UserCredentials extends BaseEntity {

    @Column(name = "login")
    private String login;

    @Column(name = "password_hashed")
    private String passwordHashed;

    @Column(name = "role")
    private String role;

    public UserCredentials(long id, OffsetDateTime createdAt, OffsetDateTime updatedAt,
                           OffsetDateTime deletedAt, String login,
                           String passwordHashed, String role) {
        super(id, createdAt, updatedAt, deletedAt);
        this.login = login;
        this.passwordHashed = passwordHashed;
        this.role = role;
    }
}

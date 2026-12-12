package senla.internship.entity;

import lombok.*;

import java.time.OffsetDateTime;
import java.time.ZonedDateTime;

@NoArgsConstructor
@Getter
@Setter
public class AppUser extends Entity {
    private UserCredentials userCredentials;
    private String firstName;
    private String middleName;
    private String lastName;
    private String email;
    private String phone;

    public AppUser(long id, OffsetDateTime createdAt, OffsetDateTime updatedAt,
                   OffsetDateTime deletedAt, UserCredentials userCredentials,
                   String firstName, String middleName, String lastName,
                   String email, String phone) {
        super(id, createdAt, updatedAt, deletedAt);
        this.userCredentials = userCredentials;
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
    }
}

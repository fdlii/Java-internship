package senla.internship.entity;

import lombok.*;

import java.time.ZonedDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class AppUser {
    private long id;
    private UserCredentials userCredentials;
    private String firstName;
    private String middleName;
    private String lastName;
    private String email;
    private String phone;
    private ZonedDateTime createdAt;
    private ZonedDateTime updatedAt;
    private ZonedDateTime deletedAt;
}

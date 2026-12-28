package senla.internship.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;
import java.util.List;

@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "app_user")
public class AppUser extends BaseEntity {

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "credentials_id")
    private UserCredentials userCredentials;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "middle_name")
    private String middleName;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "email")
    private String email;

    @Column(name = "phone")
    private String phone;

    @OneToMany(mappedBy = "appUser", fetch = FetchType.LAZY)
    List<Booking> bookings;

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

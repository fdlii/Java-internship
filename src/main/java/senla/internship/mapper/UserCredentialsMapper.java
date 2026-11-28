package senla.internship.mapper;

import org.springframework.stereotype.Component;
import senla.internship.dto.response.UserCredentialsResponseDTO;
import senla.internship.entity.UserCredentials;

@Component
public class UserCredentialsMapper {
    public UserCredentialsResponseDTO toResponseDTO(UserCredentials userCredentials) {
        if (userCredentials == null) {
            return null;
        }
        return UserCredentialsResponseDTO.builder()
                .id(userCredentials.getId())
                .login(userCredentials.getLogin())
                .passwordHashed(userCredentials.getPasswordHashed())
                .role(userCredentials.getRole())
                .build();
    }
}

package senla.internship.mapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import senla.internship.dto.response.AppUserResponseDTO;
import senla.internship.entity.AppUser;

@Component
public class AppUserMapper {
    private final UserCredentialsMapper userCredentialsMapper;

    @Autowired
    public AppUserMapper(UserCredentialsMapper userCredentialsMapper) {
        this.userCredentialsMapper = userCredentialsMapper;
    }

    public AppUserResponseDTO toResponseDTO(AppUser appUser) {
        if (appUser == null) {
            return null;
        }
        return AppUserResponseDTO.builder()
                .id(appUser.getId())
                .userCredentialsDTO(userCredentialsMapper.toResponseDTO(appUser.getUserCredentials()))
                .firstName(appUser.getFirstName())
                .middleName(appUser.getMiddleName())
                .lastName(appUser.getLastName())
                .email(appUser.getEmail())
                .phone(appUser.getPhone())
                .build();
    }
}

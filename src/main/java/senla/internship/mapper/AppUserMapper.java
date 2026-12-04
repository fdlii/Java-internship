package senla.internship.mapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import senla.internship.dto.request.AppUserRequest;
import senla.internship.dto.response.AppUserResponse;
import senla.internship.entity.AppUser;
import senla.internship.entity.UserCredentials;
import senla.internship.model.input.AppUserInputDTO;
import senla.internship.model.output.AppUserOutputDTO;

@Component
public class AppUserMapper {
    private final UserCredentialsMapper userCredentialsMapper;

    @Autowired
    public AppUserMapper(UserCredentialsMapper userCredentialsMapper) {
        this.userCredentialsMapper = userCredentialsMapper;
    }

    public AppUserInputDTO toInputDTO(AppUserRequest request) {
        return new AppUserInputDTO(request.userCredentialsId(), request.firstName(), request.middleName(),
                request.lastName(), request.email(), request.phone());
    }

    public AppUser toEntity(AppUserInputDTO input, UserCredentials userCredentials) {
        return new AppUser(0, null, null, null, userCredentials, input.firstName(), input.middleName(),
                input.lastName(), input.email(), input.phone());
    }

    public AppUserOutputDTO toOutputDTO(AppUser entity) {
        if (entity == null) {
            return null;
        }
        return new AppUserOutputDTO(entity.getId(),
                userCredentialsMapper.toOutputDTO(entity.getUserCredentials()),
                entity.getFirstName(), entity.getMiddleName(), entity.getLastName(),
                entity.getEmail(), entity.getPhone());
    }

    public AppUserResponse toResponse(AppUserOutputDTO output) {
        if (output == null) {
            return null;
        }
        return new AppUserResponse(output.id(),
                userCredentialsMapper.toResponse(output.userCredentialsDTO()),
                output.firstName(), output.middleName(), output.lastName(), output.email(), output.phone());
    }
}

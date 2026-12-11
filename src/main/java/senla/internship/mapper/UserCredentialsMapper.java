package senla.internship.mapper;

import org.springframework.stereotype.Component;
import senla.internship.dto.request.UserCredentialsRequest;
import senla.internship.dto.response.UserCredentialsResponse;
import senla.internship.entity.UserCredentials;
import senla.internship.model.input.UserCredentialsInputDTO;
import senla.internship.model.output.UserCredentialsOutputDTO;

@Component
public class UserCredentialsMapper {
    public UserCredentialsInputDTO toInputDTO(UserCredentialsRequest request) {
        return new UserCredentialsInputDTO(request.login(), request.password(), request.role());
    }

    public UserCredentials toEntity(UserCredentialsInputDTO input) {
        return new UserCredentials(0, null, null, null, input.login(), input.password(), input.role());
    }

    public UserCredentialsOutputDTO toOutputDTO(UserCredentials entity) {
        if (entity == null) {
            return null;
        }
        return new UserCredentialsOutputDTO(entity.getId(), entity.getLogin(),
                entity.getPasswordHashed(), entity.getRole());
    }

    public UserCredentialsResponse toResponse(UserCredentialsOutputDTO output) {
        if (output == null) {
            return null;
        }
        return new UserCredentialsResponse(output.id(), output.login(), output.passwordHashed(), output.role());
    }
}

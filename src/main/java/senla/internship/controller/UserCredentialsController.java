package senla.internship.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import senla.internship.dto.request.UserCredentialsRequest;
import senla.internship.dto.response.UserCredentialsResponse;
import senla.internship.mapper.UserCredentialsMapper;
import senla.internship.service.interfaces.IUserCredentialsService;

import java.util.List;

@Controller
public class UserCredentialsController {
    private final ObjectMapper objectMapper;
    private final IUserCredentialsService userCredentialsService;
    private final UserCredentialsMapper userCredentialsMapper;

    @Autowired
    public UserCredentialsController(ObjectMapper objectMapper,
                                     IUserCredentialsService userCredentialsService,
                                     UserCredentialsMapper userCredentialsMapper) {
        this.objectMapper = objectMapper;
        this.userCredentialsService = userCredentialsService;
        this.userCredentialsMapper = userCredentialsMapper;
    }

    public String findUserCredentialsById(long id) throws JsonProcessingException {
        return objectMapper.writeValueAsString(
                userCredentialsMapper.toResponse(userCredentialsService.findUserCredentialsById(id)));
    }

    public List<UserCredentialsResponse> findAllUserCredentials() {
        return userCredentialsService.findAllUserCredentials()
                .stream()
                .map(userCredentialsMapper::toResponse)
                .toList();
    }

    public long createUserCredentials(UserCredentialsRequest userCredentials) {
        return userCredentialsService.createUserCredentials(userCredentialsMapper.toInputDTO(userCredentials));
    }

    public long updateUserCredentials(long id, UserCredentialsRequest userCredentials) {
        return userCredentialsService.updateUserCredentials(id, userCredentialsMapper.toInputDTO(userCredentials));
    }

    public long deleteUserCredentials(long id) {
        return userCredentialsService.deleteUserCredentials(id);
    }
}

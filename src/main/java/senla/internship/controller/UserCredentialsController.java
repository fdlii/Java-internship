package senla.internship.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import senla.internship.dto.request.UserCredentialsRequestDTO;
import senla.internship.dto.response.UserCredentialsResponseDTO;
import senla.internship.service.interfaces.IUserCredentialsService;

import java.util.List;

@Controller
public class UserCredentialsController {
    private final ObjectMapper objectMapper;
    private final IUserCredentialsService userCredentialsService;

    @Autowired
    public UserCredentialsController(ObjectMapper objectMapper, IUserCredentialsService userCredentialsService) {
        this.objectMapper = objectMapper;
        this.userCredentialsService = userCredentialsService;
    }

    public String findUserCredentialsById(long id) throws JsonProcessingException {
        return objectMapper.writeValueAsString(userCredentialsService.findUserCredentialsById(id));
    }

    public List<UserCredentialsResponseDTO> findAllUserCredentials() {
        return userCredentialsService.findAllUserCredentials();
    }

    public long createUserCredentials(UserCredentialsRequestDTO userCredentials) {
        return userCredentialsService.createUserCredentials(userCredentials);
    }

    public long updateUserCredentials(long id, UserCredentialsRequestDTO userCredentials) {
        return userCredentialsService.updateUserCredentials(id, userCredentials);
    }

    public long deleteUserCredentials(long id) {
        return userCredentialsService.deleteUserCredentials(id);
    }
}

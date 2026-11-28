package senla.internship.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import senla.internship.dto.request.UserCredentialsRequestDTO;
import senla.internship.dto.response.UserCredentialsResponseDTO;
import senla.internship.exception.EntityNotFoundException;
import senla.internship.service.interfaces.IUserCredentialsService;

import java.util.List;

@Controller
public class UserCredentialsController {
    private final IUserCredentialsService userCredentialsService;

    @Autowired
    public UserCredentialsController(IUserCredentialsService userCredentialsService) {
        this.userCredentialsService = userCredentialsService;
    }

    public UserCredentialsResponseDTO findUserCredentialsById(long id) {
        try {
            return userCredentialsService.findUserCredentialsById(id);
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    public List<UserCredentialsResponseDTO> findAllUserCredentials() {
        return userCredentialsService.findAllUserCredentials();
    }

    public long createUserCredentials(UserCredentialsRequestDTO userCredentials) {
        return userCredentialsService.createUserCredentials(userCredentials);
    }

    public long updateUserCredentials(long id, UserCredentialsRequestDTO userCredentials) {
        try {
            return userCredentialsService.updateUserCredentials(id, userCredentials);
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        }
        return -1;
    }

    public long deleteUserCredentials(long id) {
        try {
            return userCredentialsService.deleteUserCredentials(id);
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        }
        return -1;
    }
}

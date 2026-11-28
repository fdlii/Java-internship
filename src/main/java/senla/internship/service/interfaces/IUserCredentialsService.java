package senla.internship.service.interfaces;

import senla.internship.dto.request.UserCredentialsRequestDTO;
import senla.internship.dto.response.UserCredentialsResponseDTO;

import java.util.List;

public interface IUserCredentialsService {
    UserCredentialsResponseDTO findUserCredentialsById(long id);
    List<UserCredentialsResponseDTO> findAllUserCredentials();
    long createUserCredentials(UserCredentialsRequestDTO userCredentials);
    long updateUserCredentials(long id, UserCredentialsRequestDTO userCredentials);
    long deleteUserCredentials(long id);
}

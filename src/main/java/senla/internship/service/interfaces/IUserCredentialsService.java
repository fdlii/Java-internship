package senla.internship.service.interfaces;

import senla.internship.dto.request.UserCredentialsRequestDTO;
import senla.internship.dto.response.UserCredentialsResponseDTO;
import senla.internship.exception.UserCredentialsNotFoundException;

import java.util.List;

public interface IUserCredentialsService {
    UserCredentialsResponseDTO findUserCredentialsById(long id) throws UserCredentialsNotFoundException;
    List<UserCredentialsResponseDTO> findAllUserCredentials();
    long createUserCredentials(UserCredentialsRequestDTO userCredentials);
    long updateUserCredentials(long id, UserCredentialsRequestDTO userCredentials) throws UserCredentialsNotFoundException;
    long deleteUserCredentials(long id) throws UserCredentialsNotFoundException;
}

package senla.internship.service.interfaces;

import senla.internship.model.input.UserCredentialsInputDTO;
import senla.internship.model.output.UserCredentialsOutputDTO;

import java.util.List;

public interface IUserCredentialsService {
    UserCredentialsOutputDTO findUserCredentialsById(long id);
    List<UserCredentialsOutputDTO> findAllUserCredentials();
    long createUserCredentials(UserCredentialsInputDTO userCredentials);
    long updateUserCredentials(long id, UserCredentialsInputDTO userCredentials);
    long deleteUserCredentials(long id);
}

package senla.internship.repository.interfaces;

import senla.internship.entity.UserCredentials;

import java.util.List;

public interface IUserCredentialsRepository {
    UserCredentials findUserCredentialsById(long id);
    List<UserCredentials> findAllUserCredentials();
    long createUserCredentials(UserCredentials userCredentials);
    long updateUserCredentials(long id, UserCredentials userCredentials);
    long deleteUserCredentials(long id);
}

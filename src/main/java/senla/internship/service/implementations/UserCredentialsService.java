package senla.internship.service.implementations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import senla.internship.dto.request.UserCredentialsRequestDTO;
import senla.internship.dto.response.UserCredentialsResponseDTO;
import senla.internship.repository.interfaces.IUserCredentialsRepository;
import senla.internship.service.interfaces.IUserCredentialsService;

import java.util.List;

@Service
public class UserCredentialsService implements IUserCredentialsService {
    private final IUserCredentialsRepository userCredentialsRepository;

    @Autowired
    public UserCredentialsService(IUserCredentialsRepository userCredentialsRepository) {
        this.userCredentialsRepository = userCredentialsRepository;
    }

    @Override
    public UserCredentialsResponseDTO findUserCredentialsById(long id) {
        return null;
    }

    @Override
    public List<UserCredentialsResponseDTO> findAllUserCredentials() {
        return List.of();
    }

    @Override
    public long createUserCredentials(UserCredentialsRequestDTO userCredentials) {
        return 0;
    }

    @Override
    public long updateUserCredentials(long id, UserCredentialsRequestDTO userCredentials) {
        return 0;
    }

    @Override
    public long deleteUserCredentials(long id) {
        return 0;
    }
}

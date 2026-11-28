package senla.internship.service.implementations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import senla.internship.dto.request.UserCredentialsRequestDTO;
import senla.internship.dto.response.UserCredentialsResponseDTO;
import senla.internship.entity.UserCredentials;
import senla.internship.exception.UserCredentialsNotFoundException;
import senla.internship.mapper.UserCredentialsMapper;
import senla.internship.repository.interfaces.IUserCredentialsRepository;
import senla.internship.service.interfaces.IUserCredentialsService;

import java.util.List;

@Service
public class UserCredentialsService implements IUserCredentialsService {
    private final IUserCredentialsRepository userCredentialsRepository;
    private final UserCredentialsMapper userCredentialsMapper;

    @Autowired
    public UserCredentialsService(IUserCredentialsRepository userCredentialsRepository,
                                  UserCredentialsMapper userCredentialsMapper) {
        this.userCredentialsRepository = userCredentialsRepository;
        this.userCredentialsMapper = userCredentialsMapper;
    }

    @Override
    public UserCredentialsResponseDTO findUserCredentialsById(long id) throws UserCredentialsNotFoundException {
        UserCredentials userCredentials = userCredentialsRepository.findUserCredentialsById(id);
        if (userCredentials == null) {
            throw new UserCredentialsNotFoundException(id);
        }
        return userCredentialsMapper.toResponseDTO(userCredentials);
    }

    @Override
    public List<UserCredentialsResponseDTO> findAllUserCredentials() {
        return userCredentialsRepository.findAllUserCredentials()
                .stream()
                .map(userCredentialsMapper::toResponseDTO)
                .toList();
    }

    @Override
    public long createUserCredentials(UserCredentialsRequestDTO userCredentials) {
        UserCredentials entity = UserCredentials.builder()
                .login(userCredentials.getLogin())
                .passwordHashed(userCredentials.getPassword())
                .role(userCredentials.getRole())
                .build();
        return userCredentialsRepository.createUserCredentials(entity);
    }

    @Override
    public long updateUserCredentials(long id, UserCredentialsRequestDTO userCredentials) throws UserCredentialsNotFoundException {
        UserCredentials entity = userCredentialsRepository.findUserCredentialsById(id);
        if (entity == null) {
            throw new UserCredentialsNotFoundException(id);
        }

        entity.setLogin(userCredentials.getLogin());
        entity.setPasswordHashed(userCredentials.getPassword());
        entity.setRole(userCredentials.getRole());
        return userCredentialsRepository.updateUserCredentials(id, entity);
    }

    @Override
    public long deleteUserCredentials(long id) throws UserCredentialsNotFoundException {
        UserCredentials entity = userCredentialsRepository.findUserCredentialsById(id);
        if (entity == null) {
            throw new UserCredentialsNotFoundException(id);
        }
        return userCredentialsRepository.deleteUserCredentials(id);
    }
}
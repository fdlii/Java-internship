package senla.internship.service.implementations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import senla.internship.dto.request.UserCredentialsRequestDTO;
import senla.internship.dto.response.AppUserResponseDTO;
import senla.internship.dto.response.UserCredentialsResponseDTO;
import senla.internship.entity.UserCredentials;
import senla.internship.exception.EntityNotFoundException;
import senla.internship.mapper.UserCredentialsMapper;
import senla.internship.repository.interfaces.IUserCredentialsRepository;
import senla.internship.service.interfaces.IAppUserService;
import senla.internship.service.interfaces.IUserCredentialsService;

import java.util.List;

@Service
public class UserCredentialsService implements IUserCredentialsService {
    private final IUserCredentialsRepository userCredentialsRepository;
    private final IAppUserService appUserService;
    private final UserCredentialsMapper userCredentialsMapper;

    @Autowired
    public UserCredentialsService(IUserCredentialsRepository userCredentialsRepository,
                                  IAppUserService appUserService,
                                  UserCredentialsMapper userCredentialsMapper) {
        this.userCredentialsRepository = userCredentialsRepository;
        this.appUserService = appUserService;
        this.userCredentialsMapper = userCredentialsMapper;
    }

    @Override
    public UserCredentialsResponseDTO findUserCredentialsById(long id) {
        return userCredentialsMapper.toResponseDTO(userCredentialsRepository.findUserCredentialsById(id)
                .orElseThrow(() -> new EntityNotFoundException("Учётные данные с идентификатором " + id + " не найдены")));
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
    public long updateUserCredentials(long id, UserCredentialsRequestDTO userCredentials) {
        UserCredentials entity = userCredentialsRepository.findUserCredentialsById(id)
                .orElseThrow(() -> new EntityNotFoundException("Учётные данные с идентификатором " + id + " не найдены"));

        entity.setLogin(userCredentials.getLogin());
        entity.setPasswordHashed(userCredentials.getPassword());
        entity.setRole(userCredentials.getRole());
        return userCredentialsRepository.updateUserCredentials(id, entity);
    }

    @Override
    public long deleteUserCredentials(long id) {
        userCredentialsRepository.findUserCredentialsById(id)
                .orElseThrow(() -> new EntityNotFoundException("Учётные данные с идентификатором " + id + " не найдены"));

        for (AppUserResponseDTO appUser : appUserService.findAllAppUsers()) {
            if (appUser.getUserCredentialsDTO().getId() == id) {
                appUserService.deleteAppUser(appUser.getId());
            }
        }

        return userCredentialsRepository.deleteUserCredentials(id);
    }
}
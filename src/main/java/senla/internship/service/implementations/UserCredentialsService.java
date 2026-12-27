package senla.internship.service.implementations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import senla.internship.entity.UserCredentials;
import senla.internship.exception.EntityNotFoundException;
import senla.internship.mapper.UserCredentialsMapper;
import senla.internship.model.input.UserCredentialsInputDTO;
import senla.internship.model.output.AppUserOutputDTO;
import senla.internship.model.output.UserCredentialsOutputDTO;
import senla.internship.dao.interfaces.IUserCredentialsDAO;
import senla.internship.service.interfaces.IAppUserService;
import senla.internship.service.interfaces.IUserCredentialsService;

import java.util.List;

@Service
public class UserCredentialsService implements IUserCredentialsService {
    private final IUserCredentialsDAO userCredentialsDAO;
    private final IAppUserService appUserService;
    private final UserCredentialsMapper userCredentialsMapper;

    @Autowired
    public UserCredentialsService(IUserCredentialsDAO userCredentialsDAO,
                                  IAppUserService appUserService,
                                  UserCredentialsMapper userCredentialsMapper) {
        this.userCredentialsDAO = userCredentialsDAO;
        this.appUserService = appUserService;
        this.userCredentialsMapper = userCredentialsMapper;
    }

    @Override
    public UserCredentialsOutputDTO findUserCredentialsById(long id) {
        return userCredentialsMapper.toOutputDTO(userCredentialsDAO.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Учётные данные с идентификатором " + id + " не найдены")));
    }

    @Override
    public List<UserCredentialsOutputDTO> findAllUserCredentials() {
        return userCredentialsDAO.findAll()
                .stream()
                .map(userCredentialsMapper::toOutputDTO)
                .toList();
    }

    @Override
    @Transactional
    public long createUserCredentials(UserCredentialsInputDTO userCredentials) {
        return userCredentialsDAO.create(userCredentialsMapper.toEntity(userCredentials));
    }

    @Override
    @Transactional
    public long updateUserCredentials(long id, UserCredentialsInputDTO userCredentials) {
        UserCredentials entity = userCredentialsDAO.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Учётные данные с идентификатором " + id + " не найдены"));

        entity.setLogin(userCredentials.login());
        entity.setPasswordHashed(userCredentials.password());
        entity.setRole(userCredentials.role());
        return userCredentialsDAO.update(id, entity);
    }

    @Override
    @Transactional
    public long deleteUserCredentials(long id) {
        UserCredentials userCredentials = userCredentialsDAO.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Учётные данные с идентификатором " + id + " не найдены"));

        for (AppUserOutputDTO appUser : appUserService.findAllAppUsers()) {
            if (appUser.userCredentialsDTO().id() == id) {
                appUserService.deleteAppUser(appUser.id());
            }
        }

        return userCredentialsDAO.delete(userCredentials);
    }
}

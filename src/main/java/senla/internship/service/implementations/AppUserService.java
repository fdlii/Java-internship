package senla.internship.service.implementations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import senla.internship.dto.request.AppUserRequestDTO;
import senla.internship.dto.response.AppUserResponseDTO;
import senla.internship.entity.AppUser;
import senla.internship.entity.UserCredentials;
import senla.internship.exception.AppUserNotFoundException;
import senla.internship.exception.UserCredentialsNotFoundException;
import senla.internship.mapper.AppUserMapper;
import senla.internship.repository.interfaces.IAppUserRepository;
import senla.internship.repository.interfaces.IUserCredentialsRepository;
import senla.internship.service.interfaces.IAppUserService;

import java.util.List;

@Service
public class AppUserService implements IAppUserService {
    private final IAppUserRepository appUserRepository;
    private final IUserCredentialsRepository userCredentialsRepository;
    private final AppUserMapper appUserMapper;

    @Autowired
    public AppUserService(IAppUserRepository appUserRepository,
                          IUserCredentialsRepository userCredentialsRepository,
                          AppUserMapper appUserMapper) {
        this.appUserRepository = appUserRepository;
        this.userCredentialsRepository = userCredentialsRepository;
        this.appUserMapper = appUserMapper;
    }

    @Override
    public AppUserResponseDTO findAppUserById(long id) throws AppUserNotFoundException {
        AppUser appUser = appUserRepository.findAppUserById(id);
        if (appUser == null) {
            throw new AppUserNotFoundException(id);
        }
        return appUserMapper.toResponseDTO(appUser);
    }

    @Override
    public List<AppUserResponseDTO> findAllAppUsers() {
        return appUserRepository.findAllAppUsers()
                .stream()
                .map(appUserMapper::toResponseDTO)
                .toList();
    }

    @Override
    public long createAppUser(AppUserRequestDTO appUser) throws UserCredentialsNotFoundException {
        UserCredentials userCredentials = userCredentialsRepository.findUserCredentialsById(appUser.getUserCredentialsId());
        if (userCredentials == null) {
            throw new UserCredentialsNotFoundException(appUser.getUserCredentialsId());
        }

        AppUser entity = AppUser.builder()
                .userCredentials(userCredentials)
                .firstName(appUser.getFirstName())
                .middleName(appUser.getMiddleName())
                .lastName(appUser.getLastName())
                .email(appUser.getEmail())
                .phone(appUser.getPhone())
                .build();
        return appUserRepository.createAppUser(entity);
    }

    @Override
    public long updateAppUser(long id, AppUserRequestDTO appUser) throws AppUserNotFoundException {
        AppUser entity = appUserRepository.findAppUserById(id);
        if (entity == null) {
            throw new AppUserNotFoundException(id);
        }

        entity.setFirstName(appUser.getFirstName());
        entity.setMiddleName(appUser.getMiddleName());
        entity.setLastName(appUser.getLastName());
        entity.setEmail(appUser.getEmail());
        entity.setPhone(appUser.getPhone());
        return appUserRepository.updateAppUser(id, entity);
    }

    @Override
    public long deleteAppUser(long id) throws AppUserNotFoundException {
        AppUser entity = appUserRepository.findAppUserById(id);
        if (entity == null) {
            throw new AppUserNotFoundException(id);
        }
        return appUserRepository.deleteAppUser(id);
    }
}

package senla.internship.service.implementations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import senla.internship.dto.request.AppUserRequestDTO;
import senla.internship.dto.response.AppUserResponseDTO;
import senla.internship.repository.interfaces.IAppUserRepository;
import senla.internship.repository.interfaces.IUserCredentialsRepository;
import senla.internship.service.interfaces.IAppUserService;

import java.util.List;

@Service
public class AppUserService implements IAppUserService {
    private final IAppUserRepository appUserRepository;
    private final IUserCredentialsRepository userCredentialsRepository;

    @Autowired
    public AppUserService(IAppUserRepository appUserRepository, IUserCredentialsRepository userCredentialsRepository) {
        this.appUserRepository = appUserRepository;
        this.userCredentialsRepository = userCredentialsRepository;
    }

    @Override
    public AppUserResponseDTO findAppUserById(long id) {
        return null;
    }

    @Override
    public List<AppUserResponseDTO> findAllAppUsers() {
        return List.of();
    }

    @Override
    public long createAppUser(AppUserRequestDTO appUser) {
        return 0;
    }


    @Override
    public long updateAppUser(long id, AppUserRequestDTO appUser) {
        return 0;
    }

    @Override
    public long deleteAppUser(long id) {
        return 0;
    }
}

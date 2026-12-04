package senla.internship.service.interfaces;

import senla.internship.dto.request.AppUserRequestDTO;
import senla.internship.dto.response.AppUserResponseDTO;

import java.util.List;

public interface IAppUserService {
    AppUserResponseDTO findAppUserById(long id);
    List<AppUserResponseDTO> findAllAppUsers();
    long createAppUser(AppUserRequestDTO appUser);
    long updateAppUser(long id, AppUserRequestDTO appUser);
    long deleteAppUser(long id);
}


package senla.internship.service.interfaces;

import senla.internship.dto.request.AppUserRequestDTO;
import senla.internship.dto.response.AppUserResponseDTO;
import senla.internship.exception.AppUserNotFoundException;
import senla.internship.exception.UserCredentialsNotFoundException;

import java.util.List;

public interface IAppUserService {
    AppUserResponseDTO findAppUserById(long id) throws AppUserNotFoundException;
    List<AppUserResponseDTO> findAllAppUsers();
    long createAppUser(AppUserRequestDTO appUser) throws UserCredentialsNotFoundException;
    long updateAppUser(long id, AppUserRequestDTO appUser) throws AppUserNotFoundException;
    long deleteAppUser(long id) throws AppUserNotFoundException;
}


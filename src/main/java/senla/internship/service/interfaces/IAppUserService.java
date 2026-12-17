package senla.internship.service.interfaces;

import senla.internship.model.input.AppUserInputDTO;
import senla.internship.model.output.AppUserOutputDTO;

import java.util.List;

public interface IAppUserService {
    AppUserOutputDTO findAppUserById(long id);
    List<AppUserOutputDTO> findAllAppUsers();
    long createAppUser(AppUserInputDTO appUser);
    long updateAppUser(long id, AppUserInputDTO appUser);
    long deleteAppUser(long id);
}

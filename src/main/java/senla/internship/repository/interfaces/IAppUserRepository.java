package senla.internship.repository.interfaces;

import senla.internship.entity.AppUser;

import java.util.List;
import java.util.Optional;

public interface IAppUserRepository {
    Optional<AppUser> findAppUserById(long id);
    List<AppUser> findAllAppUsers();
    long createAppUser(AppUser appUser);
    long updateAppUser(long id, AppUser appUser);
    long deleteAppUser(long id);
}

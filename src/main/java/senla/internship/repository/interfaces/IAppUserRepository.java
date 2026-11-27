package senla.internship.repository.interfaces;

import senla.internship.entity.AppUser;

import java.util.List;

public interface IAppUserRepository {
    AppUser findAppUserById(long id);
    List<AppUser> findAllAppUsers();
    long createAppUser(AppUser appUser);
    long updateAppUser(long id, AppUser appUser);
    long deleteAppUser(long id);
}

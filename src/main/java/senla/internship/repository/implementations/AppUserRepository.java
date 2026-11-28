package senla.internship.repository.implementations;

import senla.internship.entity.AppUser;
import senla.internship.repository.interfaces.IAppUserRepository;

import java.time.ZonedDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

public class AppUserRepository implements IAppUserRepository {
    private static Map<Long, AppUser> appUserDB = new HashMap<>();
    private static AtomicLong counter = new AtomicLong(0);

    @Override
    public AppUser findAppUserById(long id) {
        if (appUserDB.get(id).getDeletedAt() != null) {
            return null;
        }
        return appUserDB.get(id);
    }

    @Override
    public List<AppUser> findAllAppUsers() {
        return appUserDB.values()
                .stream()
                .filter(u -> u.getDeletedAt() == null)
                .toList();
    }

    @Override
    public long createAppUser(AppUser appUser) {
        appUser.setId(counter.getAndIncrement());
        appUserDB.put(counter.get(), appUser);
        return counter.get();
    }

    @Override
    public long updateAppUser(long id, AppUser appUser) {
        appUser.setId(id);
        appUserDB.put(id, appUser);
        return id;
    }

    @Override
    public long deleteAppUser(long id) {
        appUserDB.get(id).setDeletedAt(ZonedDateTime.now());
        return id;
    }
}

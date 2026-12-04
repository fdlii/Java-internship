package senla.internship.repository.implementations;

import org.springframework.stereotype.Repository;
import senla.internship.entity.AppUser;
import senla.internship.repository.interfaces.IAppUserRepository;

import java.time.ZonedDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class AppUserRepository implements IAppUserRepository {
    private static Map<Long, AppUser> appUserDB = new ConcurrentHashMap<>();
    private static AtomicLong counter = new AtomicLong(0);

    @Override
    public Optional<AppUser> findAppUserById(long id) {
        return Optional.ofNullable(appUserDB.get(id))
                .filter(appUser -> appUser.getDeletedAt() == null);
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
        long id = counter.getAndIncrement();
        appUser.setId(id);
        appUserDB.put(id, appUser);
        return id;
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

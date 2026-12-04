package senla.internship.repository.implementations;

import lombok.NoArgsConstructor;
import org.springframework.stereotype.Repository;
import senla.internship.entity.UserCredentials;
import senla.internship.repository.interfaces.IUserCredentialsRepository;

import java.time.ZonedDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
@NoArgsConstructor
public class UserCredentialsRepository implements IUserCredentialsRepository {
    private static Map<Long, UserCredentials> userCredentialsDB = new ConcurrentHashMap<>();
    private static AtomicLong counter = new AtomicLong(0);

    @Override
    public Optional<UserCredentials> findUserCredentialsById(long id) {
        return Optional.ofNullable(userCredentialsDB.get(id))
                .filter(userCredentials -> userCredentials.getDeletedAt() == null);
    }

    @Override
    public List<UserCredentials> findAllUserCredentials() {
        return userCredentialsDB.values()
                .stream()
                .filter(uc -> uc.getDeletedAt() == null)
                .toList();
    }

    @Override
    public long createUserCredentials(UserCredentials userCredentials) {
        long id = counter.getAndIncrement();
        userCredentials.setId(id);
        userCredentialsDB.put(id, userCredentials);
        return id;
    }

    @Override
    public long updateUserCredentials(long id, UserCredentials userCredentials) {
        userCredentials.setId(id);
        userCredentialsDB.put(id, userCredentials);
        return id;
    }

    @Override
    public long deleteUserCredentials(long id) {
        userCredentialsDB.get(id).setDeletedAt(ZonedDateTime.now());
        return id;
    }
}

package senla.internship.repository.implementations;

import lombok.NoArgsConstructor;
import org.springframework.stereotype.Repository;
import senla.internship.entity.UserCredentials;
import senla.internship.repository.interfaces.IUserCredentialsRepository;

import java.time.ZonedDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@Repository
@NoArgsConstructor
public class UserCredentialsRepository implements IUserCredentialsRepository {
    private static Map<Long, UserCredentials> userCredentialsDB = new HashMap<>();
    private static AtomicLong counter = new AtomicLong(0);

    @Override
    public UserCredentials findUserCredentialsById(long id) {
        UserCredentials userCredentials = userCredentialsDB.get(id);
        if (userCredentials == null || userCredentials.getDeletedAt() != null) {
            return null;
        }
        return userCredentials;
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

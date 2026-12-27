package senla.internship.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.transaction.annotation.Transactional;
import senla.internship.config.H2Config;
import senla.internship.dao.interfaces.IUserCredentialsDAO;
import senla.internship.entity.UserCredentials;

import java.time.OffsetDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = H2Config.class)
@Transactional
class UserCredentialsDAOTest {

    @Autowired
    private IUserCredentialsDAO userCredentialsDAO;

    @PersistenceContext
    private EntityManager entityManager;

    private UserCredentials prepared;

    @BeforeEach
    public void prepareEntity() {
        prepared = newCredentials("prepared_login");
    }

    @Test
    public void createSavesPreparedEntity() {
        long id = userCredentialsDAO.create(prepared);

        assertThat(id).isPositive();
        UserCredentials stored = entityManager.find(UserCredentials.class, id);
        assertThat(stored).isNotNull();
        assertThat(stored.getLogin()).isEqualTo("prepared_login");
        assertThat(stored.getPasswordHashed()).isEqualTo("hash_prepared_login");
    }

    @Test
    public void findByIdFindsExistingEntity() {
        long id = userCredentialsDAO.create(prepared);

        assertThat(userCredentialsDAO.findById(id))
                .isPresent()
                .get()
                .extracting(UserCredentials::getLogin)
                .isEqualTo("prepared_login");
    }

    @Test
    public void findByIdDoesNotFindMissingEntity() {
        assertThat(userCredentialsDAO.findById(Long.MAX_VALUE)).isEmpty();
    }

    @Test
    public void findAllReturnsCreatedEntities() {
        long firstId = userCredentialsDAO.create(newCredentials("first_login"));
        long secondId = userCredentialsDAO.create(newCredentials("second_login"));

        List<UserCredentials> all = userCredentialsDAO.findAll();

        assertThat(all)
                .extracting(UserCredentials::getId)
                .contains(firstId, secondId);
    }

    @Test
    public void updateUpdatesEntity() {
        long id = userCredentialsDAO.create(prepared);

        UserCredentials changed = newCredentials("updated_login");
        changed.setRole("ADMIN");
        long updatedId = userCredentialsDAO.update(id, changed);

        assertThat(updatedId).isEqualTo(id);
        entityManager.flush();
        UserCredentials stored = entityManager.find(UserCredentials.class, id);
        assertThat(stored.getLogin()).isEqualTo("updated_login");
        assertThat(stored.getRole()).isEqualTo("ADMIN");
        assertThat(stored.getUpdatedAt()).isNotEqualTo(stored.getCreatedAt());
    }

    @Test
    public void deleteMarksEntityAsDeleted() {
        long id = userCredentialsDAO.create(prepared);

        long deletedId = userCredentialsDAO.delete(prepared);

        assertThat(deletedId).isEqualTo(id);
        entityManager.flush();
        entityManager.clear();
        assertThat(userCredentialsDAO.findById(id)).isEmpty();
    }

    @Test
    public void findAllExcludesDeletedEntities() {
        long keptId = userCredentialsDAO.create(newCredentials("kept_login"));
        UserCredentials toDelete = newCredentials("deleted_login");
        long deletedId = userCredentialsDAO.create(toDelete);

        userCredentialsDAO.delete(toDelete);
        entityManager.flush();
        entityManager.clear();

        List<UserCredentials> all = userCredentialsDAO.findAll();
        assertThat(all)
                .extracting(UserCredentials::getId)
                .contains(keptId)
                .doesNotContain(deletedId);
    }

    private static UserCredentials newCredentials(String login) {
        OffsetDateTime now = OffsetDateTime.now();
        UserCredentials entity = new UserCredentials();
        entity.setLogin(login);
        entity.setPasswordHashed("hash_" + login);
        entity.setRole("USER");
        entity.setCreatedAt(now);
        entity.setUpdatedAt(now);
        return entity;
    }
}
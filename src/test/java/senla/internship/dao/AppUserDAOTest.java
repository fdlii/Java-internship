package senla.internship.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.transaction.annotation.Transactional;
import senla.internship.config.H2Config;
import senla.internship.dao.implementations.jpa.AppUserDAO;
import senla.internship.dao.interfaces.IUserCredentialsDAO;
import senla.internship.entity.AppUser;
import senla.internship.entity.UserCredentials;

import java.time.OffsetDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = H2Config.class)
@Transactional
class AppUserDAOTest {

    @Autowired
    private AppUserDAO appUserDAO;

    @Autowired
    private IUserCredentialsDAO userCredentialsDAO;

    @PersistenceContext
    private EntityManager entityManager;

    @Test
    public void findByEmailFindsExistingUser() {
        AppUser ivan = createUser("Иван", "Иванович", "Тестов", "ivan@example.com");

        assertThat(appUserDAO.findByEmail("ivan@example.com"))
                .isPresent()
                .get()
                .extracting(AppUser::getId)
                .isEqualTo(ivan.getId());
    }

    @Test
    public void findByEmailDoesNotFindMissingUser() {
        createUser("Иван", "Иванович", "Тестов", "ivan@example.com");

        assertThat(appUserDAO.findByEmail("missing@example.com")).isEmpty();
    }

    @Test
    public void findByEmailDoesNotFindDeletedUser() {
        AppUser ivan = createUser("Иван", "Иванович", "Тестов", "ivan@example.com");
        appUserDAO.delete(ivan, OffsetDateTime.now());
        entityManager.flush();
        entityManager.clear();

        assertThat(appUserDAO.findByEmail("ivan@example.com")).isEmpty();
    }

    @Test
    public void findByFMLNamesFindsByFullName() {
        AppUser ivan = createUser("Иван", "Иванович", "Тестов", "ivan@example.com");
        createUser("Пётр", "Петрович", "Петров", "petr@example.com");

        List<AppUser> found = appUserDAO.findByFMLNames("Иван", "Иванович", "Тестов");

        assertThat(found)
                .extracting(AppUser::getId)
                .containsExactly(ivan.getId());
    }

    @Test
    public void findByFMLNamesIgnoresMissingNames() {
        AppUser ivan = createUser("Иван", "Иванович", "Тестов", "ivan@example.com");
        createUser("Пётр", "Петрович", "Петров", "petr@example.com");

        List<AppUser> byLastName = appUserDAO.findByFMLNames(null, null, "Тестов");
        List<AppUser> byFirstAndLast = appUserDAO.findByFMLNames("Иван", null, "Тестов");

        assertThat(byLastName)
                .extracting(AppUser::getId)
                .containsExactly(ivan.getId());
        assertThat(byFirstAndLast)
                .extracting(AppUser::getId)
                .containsExactly(ivan.getId());
    }

    @Test
    public void findByFMLNamesDoesNotFindMissingUser() {
        createUser("Иван", "Иванович", "Тестов", "ivan@example.com");

        assertThat(appUserDAO.findByFMLNames("Никто", "Никтович", "Никтов")).isEmpty();
    }

    @Test
    public void findByFMLNamesDoesNotFindDeletedUser() {
        AppUser ivan = createUser("Иван", "Иванович", "Тестов", "ivan@example.com");
        appUserDAO.delete(ivan, OffsetDateTime.now());
        entityManager.flush();
        entityManager.clear();

        assertThat(appUserDAO.findByFMLNames("Иван", "Иванович", "Тестов")).isEmpty();
    }

    private AppUser createUser(String firstName, String middleName, String lastName, String email) {
        OffsetDateTime now = OffsetDateTime.now();

        UserCredentials credentials = new UserCredentials();
        credentials.setLogin("login_" + email);
        credentials.setPasswordHashed("hash_" + email);
        credentials.setRole("USER");
        credentials.setCreatedAt(now);
        credentials.setUpdatedAt(now);
        userCredentialsDAO.create(credentials);

        AppUser user = new AppUser();
        user.setUserCredentials(credentials);
        user.setFirstName(firstName);
        user.setMiddleName(middleName);
        user.setLastName(lastName);
        user.setEmail(email);
        user.setPhone("+70000000000");
        user.setCreatedAt(now);
        user.setUpdatedAt(now);
        appUserDAO.create(user);
        return user;
    }
}
package senla.internship.dao;

import jakarta.persistence.PersistenceContext;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.transaction.annotation.Transactional;
import senla.internship.config.H2Config;
import senla.internship.dao.implementations.jpa.UserSubscriptionDAO;
import senla.internship.dao.interfaces.IAppUserDAO;
import senla.internship.dao.interfaces.ISubscriptionDAO;
import senla.internship.dao.interfaces.IUserCredentialsDAO;
import senla.internship.entity.AppUser;
import senla.internship.entity.Subscription;
import senla.internship.entity.UserCredentials;
import senla.internship.entity.UserSubscription;

import java.time.OffsetDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = H2Config.class)
@Transactional
class UserSubscriptionDAOTest {

    @Autowired
    private UserSubscriptionDAO userSubscriptionDAO;

    @Autowired
    private IUserCredentialsDAO userCredentialsDAO;

    @Autowired
    private IAppUserDAO appUserDAO;

    @Autowired
    private ISubscriptionDAO subscriptionDAO;

    @PersistenceContext
    private EntityManager entityManager;

    private AppUser appUser;

    private Subscription subscription;

    @BeforeEach
    public void prepareFixtures() {
        appUser = createAppUser();
        subscription = createSubscription();
    }

    @Test
    public void findsOnlySubscriptionsStartedWithinLastMonth() {
        UserSubscription recent = createUserSubscription(OffsetDateTime.now().minusDays(5));
        createUserSubscription(OffsetDateTime.now().minusMonths(2));

        List<UserSubscription> found = userSubscriptionDAO.findUserSubsAtLastMonth();

        assertThat(found)
                .extracting(UserSubscription::getId)
                .containsExactly(recent.getId());
    }

    @Test
    public void returnsEmptyWhenNoSubscriptionsWithinLastMonth() {
        createUserSubscription(OffsetDateTime.now().minusMonths(2));

        assertThat(userSubscriptionDAO.findUserSubsAtLastMonth()).isEmpty();
    }

    private AppUser createAppUser() {
        OffsetDateTime now = OffsetDateTime.now();

        UserCredentials credentials = new UserCredentials();
        credentials.setLogin("user_subscription_login");
        credentials.setPasswordHashed("hash");
        credentials.setRole("USER");
        credentials.setCreatedAt(now);
        credentials.setUpdatedAt(now);
        userCredentialsDAO.create(credentials);

        AppUser user = new AppUser();
        user.setUserCredentials(credentials);
        user.setFirstName("Иван");
        user.setMiddleName("Иванович");
        user.setLastName("Тестов");
        user.setEmail("subscription@example.com");
        user.setPhone("+70000000000");
        user.setCreatedAt(now);
        user.setUpdatedAt(now);
        appUserDAO.create(user);
        return user;
    }

    private Subscription createSubscription() {
        OffsetDateTime now = OffsetDateTime.now();

        Subscription entity = new Subscription();
        entity.setName("Monthly");
        entity.setCost(1000.0);
        entity.setDiscount(0.1);
        entity.setCreatedAt(now);
        entity.setUpdatedAt(now);
        subscriptionDAO.create(entity);
        return entity;
    }

    private UserSubscription createUserSubscription(OffsetDateTime startsAt) {
        OffsetDateTime now = OffsetDateTime.now();

        UserSubscription entity = new UserSubscription();
        entity.setAppUser(appUser);
        entity.setSubscription(subscription);
        entity.setStartsAt(startsAt);
        entity.setExpiresAt(startsAt.plusMonths(1));
        entity.setFinalCost(900.0);
        entity.setFinalDiscount(0.1);
        entity.setCreatedAt(now);
        entity.setUpdatedAt(now);
        userSubscriptionDAO.create(entity);
        return entity;
    }
}
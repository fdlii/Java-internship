package senla.internship.dao.implementations.jpa;

import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;
import senla.internship.dao.interfaces.IAppUserDAO;
import senla.internship.dao.interfaces.IBookingDAO;
import senla.internship.dao.interfaces.IUserSubscriptionDAO;
import senla.internship.entity.AppUser;
import senla.internship.entity.AppUser_;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
@Primary
public class AppUserDAO extends AbstractDAO<AppUser> implements IAppUserDAO {
    private final IUserSubscriptionDAO userSubscriptionDAO;
    private final IBookingDAO bookingDAO;

    @Autowired
    public AppUserDAO(IUserSubscriptionDAO userSubscriptionDAO, IBookingDAO bookingDAO) {
        super(AppUser.class);
        this.userSubscriptionDAO = userSubscriptionDAO;
        this.bookingDAO = bookingDAO;
    }

    public Optional<AppUser> findByEmail(String email) {
        TypedQuery<AppUser> query = entityManager
                .createQuery("SELECT a FROM AppUser a JOIN FETCH a.userCredentials" +
                                     " WHERE a.email = :email AND a.deletedAt IS NULL", AppUser.class);
        query.setParameter("email", email);
        return Optional.ofNullable(query.getSingleResultOrNull());
    }

    public List<AppUser> findByFMLNames(String firstName, String middleName, String lastName) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<AppUser> cq = cb.createQuery(AppUser.class);
        Root<AppUser> root = cq.from(AppUser.class);

        List<Predicate> where = new ArrayList<>();
        if (firstName != null) {
            where.add(cb.equal(root.get(AppUser_.firstName), firstName));
        }
        if (middleName != null) {
            where.add(cb.equal(root.get(AppUser_.middleName), middleName));
        }
        if (lastName != null) {
            where.add(cb.equal(root.get(AppUser_.lastName), lastName));
        }
        where.add(cb.isNull(root.get(AppUser_.deletedAt)));

        cq.select(root)
                .where(where.toArray(new Predicate[0]));

        TypedQuery<AppUser> query = entityManager.createQuery(cq);
        return query.getResultList();
    }

    @Override
    public long delete(AppUser appUser, OffsetDateTime deleteTime) {
        bookingDAO.deleteByAppUserId(appUser.getId(), deleteTime);
        userSubscriptionDAO.deleteByAppUserId(appUser.getId(), deleteTime);
        return super.delete(appUser, deleteTime);
    }

    @Override
    public void deleteByUserCredentialsId(long id, OffsetDateTime deleteTime) {
        String jpql = "SELECT a FROM AppUser a " +
                      "WHERE a.userCredentials.id = :userCredentialsId AND a.deletedAt IS NULL";
        TypedQuery<AppUser> query = entityManager.createQuery(jpql, AppUser.class);
        query.setParameter("userCredentialsId", id);
        AppUser appUser = query.getSingleResultOrNull();
        if (appUser != null) {
            delete(appUser, deleteTime);
        }
    }
}

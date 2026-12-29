package senla.internship.dao.implementations.jpa;

import jakarta.persistence.EntityGraph;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;
import senla.internship.dao.interfaces.IUserSubscriptionDAO;
import senla.internship.entity.Booking_;
import senla.internship.entity.UserSubscription;
import senla.internship.entity.UserSubscription_;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@Repository
@Primary
public class UserSubscriptionDAO extends AbstractDAO<UserSubscription> implements IUserSubscriptionDAO {
    public UserSubscriptionDAO() {
        super(UserSubscription.class);
    }

    public List<UserSubscription> findUserSubsAtLastMonth() {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<UserSubscription> cq = cb.createQuery(UserSubscription.class);
        Root<UserSubscription> root = cq.from(UserSubscription.class);

        List<Predicate> where = new ArrayList<>();
        where.add(cb.greaterThan(root.get(UserSubscription_.startsAt), OffsetDateTime.now().minusMonths(1)));
        where.add(cb.isNull(root.get(UserSubscription_.deletedAt)));

        cq.select(root)
                .where(where.toArray(new Predicate[0]));

        TypedQuery<UserSubscription> query = entityManager.createQuery(cq);
        EntityGraph<?> graph = entityManager.getEntityGraph("Booking.withRefs");
        query.setHint("jakarta.persistence.fetchgraph", graph);
        return query.getResultList();
    }

    @Override
    public void deleteByAppUserId(long id, OffsetDateTime deleteTime) {
        String jpql = "UPDATE UserSubscription u " +
                "SET u.deletedAt = :deleteTime " +
                "WHERE u.appUser.id = :appUserId " +
                "AND u.deletedAt IS NULL";
        Query query = entityManager.createQuery(jpql);
        query.setParameter("deleteTime", deleteTime);
        query.setParameter("appUserId", id);
        query.executeUpdate();
    }

    @Override
    public void deleteBySubscriptionId(long id, OffsetDateTime deleteTime) {
        String jpql = "UPDATE UserSubscription u " +
                "SET u.deletedAt = :deleteTime " +
                "WHERE u.subscription.id = :subscriptionId " +
                "AND u.deletedAt IS NULL";
        Query query = entityManager.createQuery(jpql);
        query.setParameter("deleteTime", deleteTime);
        query.setParameter("subscriptionId", id);
        query.executeUpdate();
    }
}

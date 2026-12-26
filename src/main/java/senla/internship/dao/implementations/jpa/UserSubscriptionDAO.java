package senla.internship.dao.implementations.jpa;

import jakarta.persistence.EntityGraph;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.stereotype.Repository;
import senla.internship.dao.interfaces.IUserSubscriptionDAO;
import senla.internship.entity.Booking_;
import senla.internship.entity.UserSubscription;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@Repository
public class UserSubscriptionDAO extends AbstractDAO<UserSubscription> implements IUserSubscriptionDAO {
    public UserSubscriptionDAO() {
        super(UserSubscription.class);
    }

    public List<UserSubscription> findUserSubsAtLastMonth() {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<UserSubscription> cq = cb.createQuery(UserSubscription.class);
        Root<UserSubscription> root = cq.from(UserSubscription.class);

        List<Predicate> where = new ArrayList<>();
        where.add(cb.greaterThan(root.get(String.valueOf(Booking_.startAt)), OffsetDateTime.now().minusMonths(1)));

        cq.select(root)
                .where(where.toArray(new Predicate[0]));

        TypedQuery<UserSubscription> query = entityManager.createQuery(cq);
        EntityGraph<?> graph = entityManager.getEntityGraph("Booking.withRefs");
        query.setHint("jakarta.persistence.fetchgraph", graph);
        return query.getResultList();
    }
}

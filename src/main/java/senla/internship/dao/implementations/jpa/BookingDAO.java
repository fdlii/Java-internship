package senla.internship.dao.implementations.jpa;

import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;
import senla.internship.dao.interfaces.IBookingDAO;
import senla.internship.entity.Booking;
import senla.internship.entity.Booking_;
import senla.internship.entity.BookingStatus;

import java.util.ArrayList;
import java.util.List;

@Repository
@Primary
public class BookingDAO extends AbstractDAO<Booking> implements IBookingDAO {
    public BookingDAO() {
        super(Booking.class);
    }

    public List<Booking> findByStatusAndCapacity() {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Booking> cq = cb.createQuery(Booking.class);
        Root<Booking> root = cq.from(Booking.class);
        root.fetch(Booking_.appUser);
        root.fetch(Booking_.room);

        List<Predicate> where = new ArrayList<>();
        where.add(cb.equal(root.get(Booking_.status), BookingStatus.ACTIVE));
        where.add(cb.greaterThan(root.get(Booking_.capacity), (short) 1));

        cq.select(root)
                .where(where.toArray(new Predicate[0]));

        TypedQuery<Booking> query = entityManager.createQuery(cq);
        return query.getResultList();
    }
}

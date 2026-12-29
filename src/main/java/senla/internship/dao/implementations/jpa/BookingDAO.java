package senla.internship.dao.implementations.jpa;

import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;
import senla.internship.dao.interfaces.IBookingDAO;
import senla.internship.entity.AppUser_;
import senla.internship.entity.Booking;
import senla.internship.entity.Booking_;
import senla.internship.entity.BookingStatus;

import java.time.OffsetDateTime;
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
        where.add(cb.isNull(root.get(Booking_.deletedAt)));

        cq.select(root)
                .where(where.toArray(new Predicate[0]));

        TypedQuery<Booking> query = entityManager.createQuery(cq);
        return query.getResultList();
    }

    @Override
    public void deleteByAppUserId(long id, OffsetDateTime deleteTime) {
        String jpql = "UPDATE Booking b " +
                      "SET b.deletedAt = :deleteTime " +
                      "WHERE b.appUser.id = :appUserId " +
                      "AND b.deletedAt IS NULL";
        Query query = entityManager.createQuery(jpql);
        query.setParameter("deleteTime", deleteTime);
        query.setParameter("appUserId", id);
        query.executeUpdate();
    }

    @Override
    public void deleteByRoomId(long id, OffsetDateTime deleteTime) {
        String jpql = "UPDATE Booking b " +
                "SET b.deletedAt = :deleteTime " +
                "WHERE b.room.id = :roomId " +
                "AND b.deletedAt IS NULL";
        Query query = entityManager.createQuery(jpql);
        query.setParameter("deleteTime", deleteTime);
        query.setParameter("roomId", id);
        query.executeUpdate();
    }
}

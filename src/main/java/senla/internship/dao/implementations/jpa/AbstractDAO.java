package senla.internship.dao.implementations.jpa;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;
import senla.internship.dao.interfaces.IDAO;
import senla.internship.entity.BaseEntity;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public abstract class AbstractDAO<T extends BaseEntity> implements IDAO<T> {
    @PersistenceContext
    protected EntityManager entityManager;
    private final Class<T> entityClass;

    protected AbstractDAO(Class<T> entityClass) {
        this.entityClass = entityClass;
    }

    @Override
    public Optional<T> findById(long id) {
        TypedQuery<T> tq = entityManager
                .createQuery("SELECT e FROM :entityType e " +
                                     "WHERE e.deletedAt IS NULL AND e.id == :id", entityClass);
        tq.setParameter("entityType", entityClass.getName());
        tq.setParameter("id", id);
        return Optional.ofNullable(tq.getSingleResult());
    }

    @Override
    public List<T> findAll() {
        TypedQuery<T> tq = entityManager
                .createQuery("SELECT e FROM :entityType e WHERE e.deletedAt IS NULL", entityClass);
        tq.setParameter("entityType", entityClass.getName());
        return tq.getResultList();
    }

    @Override
    public long create(T entity) {
        entityManager.persist(entity);
        return entity.getId();
    }

    @Override
    public long update(long id, T entity) {
        entity.setId(id);
        entity.setUpdatedAt(OffsetDateTime.now());
        entityManager.merge(entity);
        return id;
    }

    @Override
    public long delete(T entity) {
        entity.setDeletedAt(OffsetDateTime.now());
        entityManager.merge(entity);
        return entity.getId();
    }
}
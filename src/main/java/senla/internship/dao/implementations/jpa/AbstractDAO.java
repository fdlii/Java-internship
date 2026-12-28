package senla.internship.dao.implementations.jpa;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.stereotype.Repository;
import senla.internship.dao.interfaces.IDAO;
import senla.internship.entity.BaseEntity;

import java.time.OffsetDateTime;
import java.util.ArrayList;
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
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<T> cq = cb.createQuery(entityClass);
        Root<T> root = cq.from(entityClass);

        List<Predicate> predicates = new ArrayList<>();
        predicates.add(cb.isNull(root.get("deletedAt")));
        predicates.add(cb.equal(root.get("id"), id));

        cq.select(root)
                .where(predicates.toArray(new Predicate[0]));
        return Optional.ofNullable(entityManager.createQuery(cq).getSingleResultOrNull());
    }

    @Override
    public List<T> findAll() {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<T> cq = cb.createQuery(entityClass);
        Root<T> root = cq.from(entityClass);
        cq.select(root).where(cb.isNull(root.get("deletedAt")));
        return entityManager.createQuery(cq).getResultList();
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
    public long delete(T entity, OffsetDateTime deleteTime) {
        entity.setDeletedAt(deleteTime);
        entityManager.merge(entity);
        return entity.getId();
    }
}
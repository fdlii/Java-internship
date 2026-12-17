package senla.internship.dao.implementations;

import senla.internship.entity.Entity;
import senla.internship.dao.interfaces.IDAO;

import java.time.OffsetDateTime;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public abstract class DAO<T extends Entity> implements IDAO<T> {
    private final AtomicLong counter = new AtomicLong(1);
    private final Map<Long, T> db = new ConcurrentHashMap<>();

    @Override
    public Optional<T> findById(long id) {
        return Optional.ofNullable(db.get(id))
                .filter(e -> e.getDeletedAt() == null);
    }

    @Override
    public List<T> findAll() {
        return db.values()
                .stream()
                .filter(e -> e.getDeletedAt() == null)
                .toList();
    }

    @Override
    public long create(T entity) {
        long id = counter.getAndIncrement();
        entity.setId(id);
        entity.setCreatedAt(OffsetDateTime.now());
        entity.setUpdatedAt(OffsetDateTime.now());
        db.put(id, entity);
        return id;
    }

    @Override
    public long update(long id, T entity) {
        entity.setId(id);
        entity.setUpdatedAt(OffsetDateTime.now());
        db.put(id, entity);
        return id;
    }

    @Override
    public long delete(long id) {
        db.get(id).setDeletedAt(OffsetDateTime.now());
        return id;
    }
}

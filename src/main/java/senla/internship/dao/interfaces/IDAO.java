package senla.internship.dao.interfaces;

import senla.internship.entity.BaseEntity;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

public interface IDAO<T extends BaseEntity> {
    Optional<T> findById(long id);
    List<T> findAll();
    long create(T entity);
    long update(long id, T entity);
    long delete(T entity, OffsetDateTime deleteTime);
}
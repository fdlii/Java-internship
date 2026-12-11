package senla.internship.dao.interfaces;

import senla.internship.entity.Entity;

import java.util.List;
import java.util.Optional;

public interface IDAO<T extends Entity> {
    Optional<T> findById(long id);
    List<T> findAll();
    long create(T entity);
    long update(long id, T entity);
    long delete(long id);
}
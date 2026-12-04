package senla.internship.dao.interfaces;

import senla.internship.entity.Entity;

import java.util.List;
import java.util.Optional;

public interface IDAO<T extends Entity> {
    Optional<T> findById(long id);
    List<T> findAll();
    long create(T appUser);
    long update(long id, T appUser);
    long delete(long id);
}
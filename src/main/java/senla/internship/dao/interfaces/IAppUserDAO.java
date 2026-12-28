package senla.internship.dao.interfaces;

import senla.internship.entity.AppUser;

import java.time.OffsetDateTime;

public interface IAppUserDAO extends IDAO<AppUser> {
    void deleteByUserCredentialsId(long id, OffsetDateTime deleteTime);
}

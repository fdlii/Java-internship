package senla.internship.dao.interfaces;

import jakarta.persistence.Query;
import senla.internship.entity.UserSubscription;

import java.time.OffsetDateTime;

public interface IUserSubscriptionDAO extends IDAO<UserSubscription> {
    void deleteByAppUserId(long id, OffsetDateTime deleteTime);
    void deleteBySubscriptionId(long id, OffsetDateTime deleteTime);
}
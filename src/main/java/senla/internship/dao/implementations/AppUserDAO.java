package senla.internship.dao.implementations;

import org.springframework.stereotype.Repository;
import senla.internship.dao.interfaces.IAppUserDAO;
import senla.internship.entity.AppUser;

@Repository
public class AppUserDAO extends DAO<AppUser> implements IAppUserDAO {

}
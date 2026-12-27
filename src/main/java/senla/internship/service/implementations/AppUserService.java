package senla.internship.service.implementations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import senla.internship.entity.AppUser;
import senla.internship.entity.UserCredentials;
import senla.internship.exception.EntityNotFoundException;
import senla.internship.mapper.AppUserMapper;
import senla.internship.model.input.AppUserInputDTO;
import senla.internship.model.output.AppUserOutputDTO;
import senla.internship.model.output.BookingOutputDTO;
import senla.internship.model.output.UserSubscriptionOutputDTO;
import senla.internship.dao.interfaces.IAppUserDAO;
import senla.internship.dao.interfaces.IUserCredentialsDAO;
import senla.internship.service.interfaces.IAppUserService;
import senla.internship.service.interfaces.IBookingService;
import senla.internship.service.interfaces.IUserSubscriptionService;

import java.util.List;

@Service
public class AppUserService implements IAppUserService {
    private final IAppUserDAO appUserDAO;
    private final IUserCredentialsDAO userCredentialsDAO;
    private final IUserSubscriptionService userSubscriptionService;
    private final IBookingService bookingService;
    private final AppUserMapper appUserMapper;

    @Autowired
    public AppUserService(IAppUserDAO appUserDAO,
                          IUserCredentialsDAO userCredentialsDAO,
                          IUserSubscriptionService userSubscriptionService,
                          IBookingService bookingService,
                          AppUserMapper appUserMapper) {
        this.appUserDAO = appUserDAO;
        this.userCredentialsDAO = userCredentialsDAO;
        this.userSubscriptionService = userSubscriptionService;
        this.bookingService = bookingService;
        this.appUserMapper = appUserMapper;
    }

    @Override
    public AppUserOutputDTO findAppUserById(long id) {
        return appUserMapper.toOutputDTO(appUserDAO.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Пользователь с идентификатором " + id + " не найден")));
    }

    @Override
    public List<AppUserOutputDTO> findAllAppUsers() {
        return appUserDAO.findAll()
                .stream()
                .map(appUserMapper::toOutputDTO)
                .toList();
    }

    @Override
    @Transactional
    public long createAppUser(AppUserInputDTO appUser) {
        UserCredentials userCredentials = userCredentialsDAO.findById(appUser.userCredentialsId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Учётные данные с идентификатором " + appUser.userCredentialsId() + " не найдены"));

        return appUserDAO.create(appUserMapper.toEntity(appUser, userCredentials));
    }

    @Override
    @Transactional
    public long updateAppUser(long id, AppUserInputDTO appUser) {
        AppUser entity = appUserDAO.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Пользователь с идентификатором " + id + " не найден"));

        entity.setFirstName(appUser.firstName());
        entity.setMiddleName(appUser.middleName());
        entity.setLastName(appUser.lastName());
        entity.setEmail(appUser.email());
        entity.setPhone(appUser.phone());
        return appUserDAO.update(id, entity);
    }

    @Override
    @Transactional
    public long deleteAppUser(long id) {
        AppUser appUser = appUserDAO.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Пользователь с идентификатором " + id + " не найден"));

        for (UserSubscriptionOutputDTO userSubscription : userSubscriptionService.findAllUserSubscriptions()) {
            if (userSubscription.appUserResponseDTO().id() == id) {
                userSubscriptionService.deleteUserSubscription(userSubscription.id());
            }
        }

        for (BookingOutputDTO booking : bookingService.findAllBookings()) {
            if (booking.appUserResponseDTO().id() == id) {
                bookingService.deleteBooking(booking.id());
            }
        }

        return appUserDAO.delete(appUser);
    }
}

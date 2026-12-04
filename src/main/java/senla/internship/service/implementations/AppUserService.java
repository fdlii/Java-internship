package senla.internship.service.implementations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import senla.internship.dto.request.AppUserRequestDTO;
import senla.internship.dto.response.AppUserResponseDTO;
import senla.internship.dto.response.BookingResponseDTO;
import senla.internship.dto.response.UserSubscriptionResponseDTO;
import senla.internship.entity.AppUser;
import senla.internship.entity.UserCredentials;
import senla.internship.exception.EntityNotFoundException;
import senla.internship.mapper.AppUserMapper;
import senla.internship.repository.interfaces.IAppUserRepository;
import senla.internship.repository.interfaces.IUserCredentialsRepository;
import senla.internship.service.interfaces.IAppUserService;
import senla.internship.service.interfaces.IBookingService;
import senla.internship.service.interfaces.IUserSubscriptionService;

import java.util.List;

@Service
public class AppUserService implements IAppUserService {
    private final IAppUserRepository appUserRepository;
    private final IUserCredentialsRepository userCredentialsRepository;
    private final IUserSubscriptionService userSubscriptionService;
    private final IBookingService bookingService;
    private final AppUserMapper appUserMapper;

    @Autowired
    public AppUserService(IAppUserRepository appUserRepository,
                          IUserCredentialsRepository userCredentialsRepository,
                          IUserSubscriptionService userSubscriptionService,
                          IBookingService bookingService,
                          AppUserMapper appUserMapper) {
        this.appUserRepository = appUserRepository;
        this.userCredentialsRepository = userCredentialsRepository;
        this.userSubscriptionService = userSubscriptionService;
        this.bookingService = bookingService;
        this.appUserMapper = appUserMapper;
    }

    @Override
    public AppUserResponseDTO findAppUserById(long id) {
        return appUserMapper.toResponseDTO(appUserRepository.findAppUserById(id)
                .orElseThrow(() -> new EntityNotFoundException("Пользователь с идентификатором " + id + " не найден")));
    }

    @Override
    public List<AppUserResponseDTO> findAllAppUsers() {
        return appUserRepository.findAllAppUsers()
                .stream()
                .map(appUserMapper::toResponseDTO)
                .toList();
    }

    @Override
    public long createAppUser(AppUserRequestDTO appUser) {
        UserCredentials userCredentials = userCredentialsRepository.findUserCredentialsById(appUser.getUserCredentialsId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Учётные данные с идентификатором " + appUser.getUserCredentialsId() + " не найдены"));

        AppUser entity = AppUser.builder()
                .userCredentials(userCredentials)
                .firstName(appUser.getFirstName())
                .middleName(appUser.getMiddleName())
                .lastName(appUser.getLastName())
                .email(appUser.getEmail())
                .phone(appUser.getPhone())
                .build();
        return appUserRepository.createAppUser(entity);
    }

    @Override
    public long updateAppUser(long id, AppUserRequestDTO appUser) {
        AppUser entity = appUserRepository.findAppUserById(id)
                .orElseThrow(() -> new EntityNotFoundException("Пользователь с идентификатором " + id + " не найден"));

        entity.setFirstName(appUser.getFirstName());
        entity.setMiddleName(appUser.getMiddleName());
        entity.setLastName(appUser.getLastName());
        entity.setEmail(appUser.getEmail());
        entity.setPhone(appUser.getPhone());
        return appUserRepository.updateAppUser(id, entity);
    }

    @Override
    public long deleteAppUser(long id) {
        appUserRepository.findAppUserById(id)
                .orElseThrow(() -> new EntityNotFoundException("Пользователь с идентификатором " + id + " не найден"));

        for (UserSubscriptionResponseDTO userSubscription : userSubscriptionService.findAllUserSubscriptions()) {
            if (userSubscription.getAppUserResponseDTO().getId() == id) {
                userSubscriptionService.deleteUserSubscription(userSubscription.getId());
            }
        }

        for (BookingResponseDTO booking : bookingService.findAllBookings()) {
            if (booking.getAppUserResponseDTO().getId() == id) {
                bookingService.deleteBooking(booking.getId());
            }
        }

        return appUserRepository.deleteAppUser(id);
    }
}

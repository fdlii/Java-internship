package senla.internship.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import senla.internship.dto.request.AppUserRequestDTO;
import senla.internship.dto.response.AppUserResponseDTO;
import senla.internship.exception.EntityNotFoundException;
import senla.internship.service.interfaces.IAppUserService;

import java.util.List;

@Controller
public class AppUserController {
    private final IAppUserService appUserService;

    @Autowired
    public AppUserController(IAppUserService appUserService) {
        this.appUserService = appUserService;
    }

    public AppUserResponseDTO findAppUserById(long id) {
        try {
            return appUserService.findAppUserById(id);
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    public List<AppUserResponseDTO> findAllAppUsers() {
        return appUserService.findAllAppUsers();
    }

    public long createAppUser(AppUserRequestDTO appUser) {
        try {
            return appUserService.createAppUser(appUser);
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        }
        return -1;
    }

    public long updateAppUser(long id, AppUserRequestDTO appUser) {
        try {
            return appUserService.updateAppUser(id, appUser);
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        }
        return -1;
    }

    public long deleteAppUser(long id) {
        try {
            return appUserService.deleteAppUser(id);
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        }
        return -1;
    }
}

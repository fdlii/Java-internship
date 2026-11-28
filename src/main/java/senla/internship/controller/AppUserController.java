package senla.internship.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import senla.internship.dto.request.AppUserRequestDTO;
import senla.internship.dto.response.AppUserResponseDTO;
import senla.internship.exception.EntityNotFoundException;
import senla.internship.service.interfaces.IAppUserService;

import java.util.List;

@Controller
public class AppUserController {
    private final ObjectMapper objectMapper;
    private final IAppUserService appUserService;

    @Autowired
    public AppUserController(ObjectMapper objectMapper, IAppUserService appUserService) {
        this.objectMapper = objectMapper;
        this.appUserService = appUserService;
    }

    public String findAppUserById(long id) {
        try {
            return objectMapper.writeValueAsString(appUserService.findAppUserById(id));
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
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

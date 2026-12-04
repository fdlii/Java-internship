package senla.internship.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import senla.internship.dto.request.AppUserRequestDTO;
import senla.internship.dto.response.AppUserResponseDTO;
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

    public String findAppUserById(long id) throws JsonProcessingException {
        return objectMapper.writeValueAsString(appUserService.findAppUserById(id));
    }

    public List<AppUserResponseDTO> findAllAppUsers() {
        return appUserService.findAllAppUsers();
    }

    public long createAppUser(AppUserRequestDTO appUser) {
        return appUserService.createAppUser(appUser);
    }

    public long updateAppUser(long id, AppUserRequestDTO appUser) {
        return appUserService.updateAppUser(id, appUser);
    }

    public long deleteAppUser(long id) {
        return appUserService.deleteAppUser(id);
    }
}

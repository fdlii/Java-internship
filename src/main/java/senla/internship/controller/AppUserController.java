package senla.internship.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import senla.internship.dto.request.AppUserRequest;
import senla.internship.dto.response.AppUserResponse;
import senla.internship.mapper.AppUserMapper;
import senla.internship.service.interfaces.IAppUserService;

import java.util.List;

@Controller
public class AppUserController {
    private final ObjectMapper objectMapper;
    private final IAppUserService appUserService;
    private final AppUserMapper appUserMapper;

    @Autowired
    public AppUserController(ObjectMapper objectMapper, IAppUserService appUserService,
                             AppUserMapper appUserMapper) {
        this.objectMapper = objectMapper;
        this.appUserService = appUserService;
        this.appUserMapper = appUserMapper;
    }

    public String findAppUserById(long id) throws JsonProcessingException {
        return objectMapper.writeValueAsString(appUserMapper.toResponse(appUserService.findAppUserById(id)));
    }

    public List<AppUserResponse> findAllAppUsers() {
        return appUserService.findAllAppUsers()
                .stream()
                .map(appUserMapper::toResponse)
                .toList();
    }

    public long createAppUser(AppUserRequest appUser) {
        return appUserService.createAppUser(appUserMapper.toInputDTO(appUser));
    }

    public long updateAppUser(long id, AppUserRequest appUser) {
        return appUserService.updateAppUser(id, appUserMapper.toInputDTO(appUser));
    }

    public long deleteAppUser(long id) {
        return appUserService.deleteAppUser(id);
    }
}

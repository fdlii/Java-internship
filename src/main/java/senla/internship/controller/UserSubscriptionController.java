package senla.internship.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import senla.internship.dto.request.CreateUserSubscriptionRequest;
import senla.internship.dto.request.UpdateUserSubscriptionRequest;
import senla.internship.dto.response.UserSubscriptionResponse;
import senla.internship.mapper.UserSubscriptionMapper;
import senla.internship.service.interfaces.IUserSubscriptionService;

import java.util.List;

@Controller
public class UserSubscriptionController {
    private final ObjectMapper objectMapper;
    private final IUserSubscriptionService userSubscriptionService;
    private final UserSubscriptionMapper userSubscriptionMapper;

    @Autowired
    public UserSubscriptionController(ObjectMapper objectMapper,
                                      IUserSubscriptionService userSubscriptionService,
                                      UserSubscriptionMapper userSubscriptionMapper) {
        this.objectMapper = objectMapper;
        this.userSubscriptionService = userSubscriptionService;
        this.userSubscriptionMapper = userSubscriptionMapper;
    }

    public String findUserSubscriptionById(long id) throws JsonProcessingException {
        return objectMapper.writeValueAsString(
                userSubscriptionMapper.toResponse(userSubscriptionService.findUserSubscriptionById(id)));
    }

    public List<UserSubscriptionResponse> findAllUserSubscriptions() {
        return userSubscriptionService.findAllUserSubscriptions()
                .stream()
                .map(userSubscriptionMapper::toResponse)
                .toList();
    }

    public long createUserSubscription(CreateUserSubscriptionRequest userSubscription) {
        return userSubscriptionService.createUserSubscription(
                userSubscriptionMapper.toInputDTO(userSubscription));
    }

    public long updateUserSubscription(long id, UpdateUserSubscriptionRequest userSubscription) {
        return userSubscriptionService.updateUserSubscription(id,
                userSubscriptionMapper.toInputDTO(userSubscription));
    }

    public long deleteUserSubscription(long id) {
        return userSubscriptionService.deleteUserSubscription(id);
    }
}

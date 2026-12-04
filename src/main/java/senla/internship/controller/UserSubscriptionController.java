package senla.internship.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import senla.internship.dto.request.CreateUserSubscriptionRequestDTO;
import senla.internship.dto.request.UpdateUserSubscriptionRequestDTO;
import senla.internship.dto.response.UserSubscriptionResponseDTO;
import senla.internship.service.interfaces.IUserSubscriptionService;

import java.util.List;

@Controller
public class UserSubscriptionController {
    private final ObjectMapper objectMapper;
    private final IUserSubscriptionService userSubscriptionService;

    @Autowired
    public UserSubscriptionController(ObjectMapper objectMapper, IUserSubscriptionService userSubscriptionService) {
        this.objectMapper = objectMapper;
        this.userSubscriptionService = userSubscriptionService;
    }

    public String findUserSubscriptionById(long id) throws JsonProcessingException {
        return objectMapper.writeValueAsString(userSubscriptionService.findUserSubscriptionById(id));
    }

    public List<UserSubscriptionResponseDTO> findAllUserSubscriptions() {
        return userSubscriptionService.findAllUserSubscriptions();
    }

    public long createUserSubscription(CreateUserSubscriptionRequestDTO userSubscription) {
        return userSubscriptionService.createUserSubscription(userSubscription);
    }

    public long updateUserSubscription(long id, UpdateUserSubscriptionRequestDTO userSubscription) {
        return userSubscriptionService.updateUserSubscription(id, userSubscription);
    }

    public long deleteUserSubscription(long id) {
        return userSubscriptionService.deleteUserSubscription(id);
    }
}

package senla.internship.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import senla.internship.dto.request.CreateUserSubscriptionRequestDTO;
import senla.internship.dto.request.UpdateUserSubscriptionRequestDTO;
import senla.internship.dto.response.UserSubscriptionResponseDTO;
import senla.internship.exception.EntityNotFoundException;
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

    public String findUserSubscriptionById(long id) {
        try {
            return objectMapper.writeValueAsString(userSubscriptionService.findUserSubscriptionById(id));
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    public List<UserSubscriptionResponseDTO> findAllUserSubscriptions() {
        return userSubscriptionService.findAllUserSubscriptions();
    }

    public long createUserSubscription(CreateUserSubscriptionRequestDTO userSubscription) {
        try {
            return userSubscriptionService.createUserSubscription(userSubscription);
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        }
        return -1;
    }

    public long updateUserSubscription(long id, UpdateUserSubscriptionRequestDTO userSubscription) {
        try {
            return userSubscriptionService.updateUserSubscription(id, userSubscription);
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        }
        return -1;
    }

    public long deleteUserSubscription(long id) {
        try {
            return userSubscriptionService.deleteUserSubscription(id);
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        }
        return -1;
    }
}

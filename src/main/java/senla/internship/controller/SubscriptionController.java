package senla.internship.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import senla.internship.dto.request.SubscriptionRequestDTO;
import senla.internship.dto.response.SubscriptionResponseDTO;
import senla.internship.exception.EntityNotFoundException;
import senla.internship.service.interfaces.ISubscriptionService;

import java.util.List;

@Controller
public class SubscriptionController {
    private final ObjectMapper objectMapper;
    private final ISubscriptionService subscriptionService;

    @Autowired
    public SubscriptionController(ObjectMapper objectMapper, ISubscriptionService subscriptionService) {
        this.objectMapper = objectMapper;
        this.subscriptionService = subscriptionService;
    }

    public String findSubscriptionById(long id) {
        try {
            return objectMapper.writeValueAsString(subscriptionService.findSubscriptionById(id));
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    public List<SubscriptionResponseDTO> findAllSubscriptions() {
        return subscriptionService.findAllSubscriptions();
    }

    public long createSubscription(SubscriptionRequestDTO subscription) {
        return subscriptionService.createSubscription(subscription);
    }

    public long updateSubscription(long id, SubscriptionRequestDTO subscription) {
        try {
            return subscriptionService.updateSubscription(id, subscription);
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        }
        return -1;
    }

    public long deleteSubscription(long id) {
        try {
            return subscriptionService.deleteSubscription(id);
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        }
        return -1;
    }
}

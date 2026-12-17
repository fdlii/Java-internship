package senla.internship.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import senla.internship.dto.request.SubscriptionRequest;
import senla.internship.dto.response.SubscriptionResponse;
import senla.internship.mapper.SubscriptionMapper;
import senla.internship.service.interfaces.ISubscriptionService;

import java.util.List;

@Controller
public class SubscriptionController {
    private final ObjectMapper objectMapper;
    private final ISubscriptionService subscriptionService;
    private final SubscriptionMapper subscriptionMapper;

    @Autowired
    public SubscriptionController(ObjectMapper objectMapper, ISubscriptionService subscriptionService,
                                  SubscriptionMapper subscriptionMapper) {
        this.objectMapper = objectMapper;
        this.subscriptionService = subscriptionService;
        this.subscriptionMapper = subscriptionMapper;
    }

    public String findSubscriptionById(long id) throws JsonProcessingException {
        return objectMapper.writeValueAsString(
                subscriptionMapper.toResponse(subscriptionService.findSubscriptionById(id)));
    }

    public List<SubscriptionResponse> findAllSubscriptions() {
        return subscriptionService.findAllSubscriptions()
                .stream()
                .map(subscriptionMapper::toResponse)
                .toList();
    }

    public long createSubscription(SubscriptionRequest subscription) {
        return subscriptionService.createSubscription(subscriptionMapper.toInputDTO(subscription));
    }

    public long updateSubscription(long id, SubscriptionRequest subscription) {
        return subscriptionService.updateSubscription(id, subscriptionMapper.toInputDTO(subscription));
    }

    public long deleteSubscription(long id) {
        return subscriptionService.deleteSubscription(id);
    }
}

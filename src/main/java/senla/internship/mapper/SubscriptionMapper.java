package senla.internship.mapper;

import org.springframework.stereotype.Component;
import senla.internship.dto.response.SubscriptionResponseDTO;
import senla.internship.entity.Subscription;

@Component
public class SubscriptionMapper {
    public SubscriptionResponseDTO toResponseDTO(Subscription subscription) {
        if (subscription == null) {
            return null;
        }
        return SubscriptionResponseDTO.builder()
                .id(subscription.getId())
                .name(subscription.getName())
                .cost(subscription.getCost())
                .discount(subscription.getDiscount())
                .build();
    }
}

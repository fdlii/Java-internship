package senla.internship.mapper;

import org.springframework.stereotype.Component;
import senla.internship.dto.request.SubscriptionRequest;
import senla.internship.dto.response.SubscriptionResponse;
import senla.internship.entity.Subscription;
import senla.internship.model.input.SubscriptionInputDTO;
import senla.internship.model.output.SubscriptionOutputDTO;

@Component
public class SubscriptionMapper {
    public SubscriptionInputDTO toInputDTO(SubscriptionRequest request) {
        return new SubscriptionInputDTO(request.name(), request.cost(), request.discount());
    }

    public Subscription toEntity(SubscriptionInputDTO input) {
        return new Subscription(0, null, null, null, input.name(), input.cost(), input.discount());
    }

    public SubscriptionOutputDTO toOutputDTO(Subscription entity) {
        if (entity == null) {
            return null;
        }
        return new SubscriptionOutputDTO(entity.getId(), entity.getName(), entity.getCost(), entity.getDiscount());
    }

    public SubscriptionResponse toResponse(SubscriptionOutputDTO output) {
        if (output == null) {
            return null;
        }
        return new SubscriptionResponse(output.id(), output.name(), output.cost(), output.discount());
    }
}

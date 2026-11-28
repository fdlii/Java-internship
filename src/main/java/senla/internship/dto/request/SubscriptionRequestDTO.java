package senla.internship.dto.request;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class SubscriptionRequestDTO {
    private String name;
    private double cost;
    private double discount;
}

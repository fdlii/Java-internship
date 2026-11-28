package senla.internship.dto.response;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class SubscriptionResponseDTO {
    private long id;
    private String name;
    private double cost;
    private double discount;
}

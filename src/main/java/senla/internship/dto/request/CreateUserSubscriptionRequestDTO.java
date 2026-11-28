package senla.internship.dto.request;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class CreateUserSubscriptionRequestDTO {
    private long appUserId;
    private long subscriptionId;
    private short numberOfMonth;
}
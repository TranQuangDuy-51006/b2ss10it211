package re.b2ss10it211.dto;

import lombok.Data;

@Data
public class PayRequest {
    private Long orderId;
    private Long userId;
    private Double amount;
}


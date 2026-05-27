package re.b2ss10it211.dto;

import lombok.Data;

@Data
public class CreateOrderRequest {
    private Long userId;
    private Double totalAmount;
}


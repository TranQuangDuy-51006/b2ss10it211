package re.b2ss10it211.dto;

import lombok.Data;

@Data
public class CreateAccountRequest {
    private Long userId;
    private Double balance;
}


package re.b2ss10it211.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import re.b2ss10it211.dto.PayRequest;
import re.b2ss10it211.exception.BusinessException;
import re.b2ss10it211.service.PaymentService;

@RestController
@RequestMapping("/api/payment")
@RequiredArgsConstructor
public class PaymentController {
    private final PaymentService paymentService;

    @PostMapping("/pay")
    public ResponseEntity<?> pay(@RequestBody PayRequest req) {
        try {
            paymentService.pay(req.getOrderId(), req.getUserId(), req.getAmount());
            return ResponseEntity.ok("Payment successful");
        } catch (BusinessException be) {
            return ResponseEntity.badRequest().body(be.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Internal server error");
        }
    }
}


package re.b2ss10it211.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import re.b2ss10it211.dto.CreateOrderRequest;
import re.b2ss10it211.exception.BusinessException;
import re.b2ss10it211.model.Order;
import re.b2ss10it211.service.OrderService;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<?> createOrder(@RequestBody CreateOrderRequest req) {
        try {
            Order created = orderService.createOrder(req.getUserId(), req.getTotalAmount());
            return ResponseEntity.ok(created);
        } catch (BusinessException be) {
            return ResponseEntity.badRequest().body(be.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Internal server error");
        }
    }
}


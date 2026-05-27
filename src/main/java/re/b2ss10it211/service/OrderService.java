package re.b2ss10it211.service;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import re.b2ss10it211.exception.BusinessException;
import re.b2ss10it211.model.Order;
import re.b2ss10it211.model.User;
import re.b2ss10it211.repository.OrderRepository;
import re.b2ss10it211.repository.UserRepository;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OrderService {
    private static final Logger log = LoggerFactory.getLogger(OrderService.class);

    private final UserRepository userRepository;
    private final OrderRepository orderRepository;

    public Order createOrder(Long userId, Double totalAmount) {
        Optional<User> userOpt = userRepository.findById(userId);
        if (userOpt.isEmpty()) {
            log.warn("Create order failed - user not found: {}", userId);
            throw new BusinessException("User not found");
        }

        Order order = new Order();
        order.setUser(userOpt.get());
        order.setTotalAmount(totalAmount != null ? totalAmount : 0.0);
        order.setStatus("PENDING");
        Order saved = orderRepository.save(order);
        log.info("Created order {} for user {} amount={}", saved.getId(), userId, saved.getTotalAmount());
        return saved;
    }
}


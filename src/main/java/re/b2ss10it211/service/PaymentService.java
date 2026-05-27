package re.b2ss10it211.service;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import re.b2ss10it211.exception.BusinessException;
import re.b2ss10it211.model.Order;
import re.b2ss10it211.model.User;
import re.b2ss10it211.model.UserAccount;
import re.b2ss10it211.repository.OrderRepository;
import re.b2ss10it211.repository.UserAccountRepository;
import re.b2ss10it211.repository.UserRepository;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private static final Logger log = LoggerFactory.getLogger(PaymentService.class);

    private final UserRepository userRepository;
    private final UserAccountRepository userAccountRepository;
    private final OrderRepository orderRepository;

    @Transactional
    public void pay(Long orderId, Long userId, Double amount) {
        try {
            // Simulate DB connection failure for testing
            if (amount != null && amount.intValue() == 9999) {
                throw new RuntimeException("Đứt kết nối DB");
            }

            Optional<User> userOpt = userRepository.findById(userId);
            if (userOpt.isEmpty()) {
                log.warn("Payment failed - user not found: userId={}", userId);
                throw new BusinessException("User not found");
            }

            Optional<Order> orderOpt = orderRepository.findById(orderId);
            if (orderOpt.isEmpty()) {
                log.warn("Payment failed - order not found: orderId={}", orderId);
                throw new BusinessException("Order not found");
            }

            Order order = orderOpt.get();
            if (!order.getUser().getId().equals(userId)) {
                log.warn("Payment failed - order {} does not belong to user {}", orderId, userId);
                throw new BusinessException("Order does not belong to user");
            }

            if ("PAID".equalsIgnoreCase(order.getStatus())) {
                log.warn("Payment failed - order {} already PAID", orderId);
                throw new BusinessException("Order already PAID");
            }

            Optional<UserAccount> accountOpt = userAccountRepository.findByUserId(userId);
            if (accountOpt.isEmpty()) {
                log.warn("Payment failed - account not found for user {}", userId);
                throw new BusinessException("User account not found");
            }

            UserAccount account = accountOpt.get();
            if (account.getBalance() < amount) {
                log.warn("Payment failed - insufficient balance for user {}: balance={} required={}", userId, account.getBalance(), amount);
                throw new BusinessException("Insufficient balance");
            }

            // deduct and save
            account.setBalance(account.getBalance() - amount);
            userAccountRepository.save(account);

            order.setStatus("PAID");
            orderRepository.save(order);

            log.info("Payment successful - orderId={} userId={} amount={}", orderId, userId, amount);
        } catch (BusinessException be) {
            // Business exceptions already logged as WARN above. Re-throw to controller.
            throw be;
        } catch (Exception e) {
            // Any other exception is considered system/DB error -> log stacktrace
            log.error("System error while processing payment for order {} by user {}", orderId, userId, e);
            throw e; // Rethrow to trigger rollback
        }
    }
}


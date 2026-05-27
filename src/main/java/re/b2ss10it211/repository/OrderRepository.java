package re.b2ss10it211.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import re.b2ss10it211.model.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
}


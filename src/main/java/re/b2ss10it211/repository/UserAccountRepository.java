package re.b2ss10it211.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import re.b2ss10it211.model.UserAccount;
import java.util.Optional;

public interface UserAccountRepository extends JpaRepository<UserAccount, Long> {
    Optional<UserAccount> findByUserId(Long userId);
}


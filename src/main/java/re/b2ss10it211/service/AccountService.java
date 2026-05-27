package re.b2ss10it211.service;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import re.b2ss10it211.exception.BusinessException;
import re.b2ss10it211.model.User;
import re.b2ss10it211.model.UserAccount;
import re.b2ss10it211.repository.UserAccountRepository;
import re.b2ss10it211.repository.UserRepository;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AccountService {
    private static final Logger log = LoggerFactory.getLogger(AccountService.class);

    private final UserRepository userRepository;
    private final UserAccountRepository userAccountRepository;

    public UserAccount createAccount(Long userId, Double balance) {
        Optional<User> userOpt = userRepository.findById(userId);
        if (userOpt.isEmpty()) {
            log.warn("Create account failed - user not found: {}", userId);
            throw new BusinessException("User not found");
        }

        if (userAccountRepository.findByUserId(userId).isPresent()) {
            log.warn("Create account failed - account already exists for user {}", userId);
            throw new BusinessException("Account already exists");
        }

        UserAccount acc = new UserAccount();
        acc.setUser(userOpt.get());
        acc.setBalance(balance != null ? balance : 0.0);
        UserAccount saved = userAccountRepository.save(acc);
        log.info("Created account for user {} with balance={}", userId, saved.getBalance());
        return saved;
    }
}


package re.b2ss10it211.controller;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import re.b2ss10it211.dto.CreateUserRequest;
import re.b2ss10it211.model.User;
import re.b2ss10it211.repository.UserRepository;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private static final Logger log = LoggerFactory.getLogger(UserController.class);

    private final UserRepository userRepository;

    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody CreateUserRequest req) {
        User u = new User();
        u.setUsername(req.getUsername());
        u.setEmail(req.getEmail());
        User saved = userRepository.save(u);
        log.info("Created user {} ({})", saved.getId(), saved.getUsername());
        return ResponseEntity.ok(saved);
    }
}


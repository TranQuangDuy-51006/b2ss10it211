package re.b2ss10it211.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import re.b2ss10it211.dto.CreateAccountRequest;
import re.b2ss10it211.exception.BusinessException;
import re.b2ss10it211.model.UserAccount;
import re.b2ss10it211.service.AccountService;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {
    private final AccountService accountService;

    @PostMapping
    public ResponseEntity<?> createAccount(@RequestBody CreateAccountRequest req) {
        try {
            UserAccount created = accountService.createAccount(req.getUserId(), req.getBalance());
            return ResponseEntity.ok(created);
        } catch (BusinessException be) {
            return ResponseEntity.badRequest().body(be.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Internal server error");
        }
    }
}


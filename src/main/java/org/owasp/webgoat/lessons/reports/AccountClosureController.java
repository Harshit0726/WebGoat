package org.owasp.webgoat.lessons.reports;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AccountClosureController {

  private final AccountService accounts;

  public AccountClosureController(AccountService accounts) {
    this.accounts = accounts;
  }

  @GetMapping("/account/close")
  public ResponseEntity<String> close(@AuthenticationPrincipal UserDetails user) {
    accounts.deleteAccount(user.getUsername());
    return ResponseEntity.ok("Account closed");
  }
}

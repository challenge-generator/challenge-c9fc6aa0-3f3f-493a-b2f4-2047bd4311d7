// TODO(reto): archivo stubbeado; implementa los cuerpos.
package infrastructure.inbound;

import application.AccountService;
import domain.model.AccountDto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @GetMapping("/{id}/balance")
    public ResponseEntity<BalanceResponse> getBalance(@PathVariable("id") Long accountId) {
      throw new UnsupportedOperationException("TODO(reto): getBalance");
    }

    @PostMapping("/{id}/deposit")
    public ResponseEntity<AccountDto> deposit(
            @PathVariable("id") Long accountId,
            @Valid @RequestBody DepositRequest request) {
              throw new UnsupportedOperationException("TODO(reto): deposit");
            }

    @PostMapping("/{id}/withdraw")
    public ResponseEntity<AccountDto> withdraw(
            @PathVariable("id") Long accountId,
            @Valid @RequestBody WithdrawRequest request) {
              throw new UnsupportedOperationException("TODO(reto): withdraw");
            }

    public record BalanceResponse(double balance) {}

    public record DepositRequest(@NotNull @Positive BigDecimal amount) {}

    public record WithdrawRequest(@NotNull @Positive BigDecimal amount) {}
}
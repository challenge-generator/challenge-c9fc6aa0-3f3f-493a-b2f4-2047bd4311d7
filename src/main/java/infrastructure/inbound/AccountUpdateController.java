// TODO(reto): archivo stubbeado; implementa los cuerpos.
package infrastructure.inbound;

import application.AccountService;
import domain.model.AccountDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/accounts")
public class AccountUpdateController {

    private final AccountService accountService;

    public AccountUpdateController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PutMapping("/{id}")
    public ResponseEntity<AccountDto> updateAccount(
            @PathVariable("id") Long accountId,
            @RequestBody AccountDto accountDto) {
              throw new UnsupportedOperationException("TODO(reto): updateAccount");
            }

    @PatchMapping("/{id}")
    public ResponseEntity<AccountDto> patchAccount(
            @PathVariable("id") Long accountId,
            @RequestBody Map<String, Object> updates) {
              throw new UnsupportedOperationException("TODO(reto): patchAccount");
            }
}
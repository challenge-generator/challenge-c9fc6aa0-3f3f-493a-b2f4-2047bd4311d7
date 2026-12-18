package adapter.controller;

import domain.model.Account;
import domain.model.AccountDto;
import domain.model.AccountNotFoundException;
import domain.port.AccountRepository;
import domain.port.IdempotencyKeyRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountRepository accountRepository;
    private final IdempotencyKeyRepository idempotencyKeyRepository;

    public AccountController(AccountRepository accountRepository, IdempotencyKeyRepository idempotencyKeyRepository) {
        this.accountRepository = accountRepository;
        this.idempotencyKeyRepository = idempotencyKeyRepository;
    }

    @GetMapping
    public ResponseEntity<List<AccountDto>> getAllAccounts() {
        List<AccountDto> accounts = accountRepository.findAll().stream()
                .map(AccountDto::fromAccount)
                .toList();
        return ResponseEntity.ok(accounts);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AccountDto> getAccountById(@PathVariable String id) {
        return accountRepository.findById(id)
                .map(account -> ResponseEntity.ok(AccountDto.fromAccount(account)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<AccountDto> createAccount(
            @Valid @RequestBody AccountDto accountDto,
            @RequestHeader(value = "Idempotency-Key", required = false) String idempotencyKey) {
        
        if (idempotencyKey != null && idempotencyKeyRepository.existsById(idempotencyKey)) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        Account account = accountDto.toAccount();
        Account savedAccount = accountRepository.save(account);

        if (idempotencyKey != null) {
            idempotencyKeyRepository.save(idempotencyKey);
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(AccountDto.fromAccount(savedAccount));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AccountDto> updateAccount(
            @PathVariable String id,
            @Valid @RequestBody AccountDto accountDto) {
        
        return accountRepository.findById(id)
                .map(existingAccount -> {
                    Account updatedAccount = new Account(
                            id,
                            accountDto.balance(),
                            accountDto.accountHolder(),
                            accountDto.accountType()
                    );
                    Account savedAccount = accountRepository.save(updatedAccount);
                    return ResponseEntity.ok(AccountDto.fromAccount(savedAccount));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}")
    public ResponseEntity<AccountDto> patchAccount(
            @PathVariable String id,
            @RequestBody Map<String, Object> updates) {
        
        return accountRepository.findById(id)
                .map(existingAccount -> {
                    if (updates.containsKey("balance")) {
                        existingAccount.updateBalance((Double) updates.get("balance"));
                    }
                    if (updates.containsKey("accountHolder")) {
                        existingAccount.updateAccountHolder((String) updates.get("accountHolder"));
                    }
                    if (updates.containsKey("accountType")) {
                        existingAccount.updateAccountType((String) updates.get("accountType"));
                    }
                    Account savedAccount = accountRepository.save(existingAccount);
                    return ResponseEntity.ok(AccountDto.fromAccount(savedAccount));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAccount(@PathVariable String id) {
        if (!accountRepository.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        accountRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @ExceptionHandler(AccountNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleAccountNotFound(AccountNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", ex.getMessage()));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleIllegalArgument(IllegalArgumentException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Map.of("error", ex.getMessage()));
    }
}
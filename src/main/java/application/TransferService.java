// TODO(reto): archivo stubbeado; implementa los cuerpos.
package application;

import domain.model.AccountDto;
import domain.port.AccountRepository;
import domain.port.IdempotencyKeyRepository;

import java.math.BigDecimal;

public class TransferService {

    private final AccountRepository accountRepository;
    private final IdempotencyKeyRepository idempotencyKeyRepository;

    public TransferService(AccountRepository accountRepository, 
                          IdempotencyKeyRepository idempotencyKeyRepository) {
        this.accountRepository = accountRepository;
        this.idempotencyKeyRepository = idempotencyKeyRepository;
    }

    public AccountDto transfer(Long fromAccountId, Long toAccountId, 
                               BigDecimal amount, String idempotencyKey) {
                                 throw new UnsupportedOperationException("TODO(reto): transfer");
                               }
}
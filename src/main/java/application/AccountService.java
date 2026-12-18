// TODO(reto): archivo stubbeado; implementa los cuerpos.
package com.example.reto.application;

import com.example.reto.domain.model.AccountDto;
import com.example.reto.domain.port.AccountRepository;

import java.math.BigDecimal;

public class AccountService {

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public AccountDto getBalance(Long accountId) {
      throw new UnsupportedOperationException("TODO(reto): getBalance");
    }

    public AccountDto deposit(Long accountId, BigDecimal amount) {
      throw new UnsupportedOperationException("TODO(reto): deposit");
    }

    public AccountDto withdraw(Long accountId, BigDecimal amount) {
      throw new UnsupportedOperationException("TODO(reto): withdraw");
    }
}
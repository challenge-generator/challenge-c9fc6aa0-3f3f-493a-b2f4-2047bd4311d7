package domain.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.util.Objects;

public record AccountDto(
    @NotNull String id,
    @NotNull @Positive double balance,
    @NotNull String accountHolder,
    @NotNull String accountType
) {
    public AccountDto {
        Objects.requireNonNull(id, "Account ID cannot be null");
        Objects.requireNonNull(accountHolder, "Account holder cannot be null");
        Objects.requireNonNull(accountType, "Account type cannot be null");
        if (balance < 0) {
            throw new IllegalArgumentException("Balance cannot be negative");
        }
    }

    public static AccountDto fromAccount(Account account) {
        return new AccountDto(
            account.getId(),
            account.getBalance(),
            account.getAccountHolder(),
            account.getAccountType()
        );
    }

    public Account toAccount() {
        return new Account(
            this.id,
            this.balance,
            this.accountHolder,
            this.accountType
        );
    }
}
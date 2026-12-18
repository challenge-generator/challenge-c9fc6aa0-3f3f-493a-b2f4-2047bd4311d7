package domain.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.util.Objects;

public class Account {
    @NotNull
    private final String id;
    @NotNull
    @Positive
    private double balance;
    @NotNull
    private String accountHolder;
    @NotNull
    private String accountType;

    public Account(String id, double balance, String accountHolder, String accountType) {
        this.id = Objects.requireNonNull(id, "Account ID cannot be null");
        this.balance = balance > 0 ? balance : 0;
        this.accountHolder = Objects.requireNonNull(accountHolder, "Account holder cannot be null");
        this.accountType = Objects.requireNonNull(accountType, "Account type cannot be null");
    }

    public String getId() {
        return id;
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public String getAccountType() {
        return accountType;
    }

    public void updateBalance(double newBalance) {
        if (newBalance < 0) {
            throw new IllegalArgumentException("Balance cannot be negative");
        }
        this.balance = newBalance;
    }

    public void updateAccountHolder(String newAccountHolder) {
        this.accountHolder = Objects.requireNonNull(newAccountHolder, "Account holder cannot be null");
    }

    public void updateAccountType(String newAccountType) {
        this.accountType = Objects.requireNonNull(newAccountType, "Account type cannot be null");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Account account = (Account) o;
        return Double.compare(account.balance, balance) == 0 &&
               id.equals(account.id) &&
               accountHolder.equals(account.accountHolder) &&
               accountType.equals(account.accountType);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, balance, accountHolder, accountType);
    }
}
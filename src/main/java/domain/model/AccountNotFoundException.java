package domain.model;

public class AccountNotFoundException extends RuntimeException {
    private final String accountId;

    public AccountNotFoundException(String accountId) {
        super("Account with ID " + accountId + " not found");
        this.accountId = accountId;
    }

    public AccountNotFoundException(String accountId, Throwable cause) {
        super("Account with ID " + accountId + " not found", cause);
        this.accountId = accountId;
    }

    public String getAccountId() {
        return accountId;
    }
}
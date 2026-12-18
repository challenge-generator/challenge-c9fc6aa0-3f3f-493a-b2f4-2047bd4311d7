package domain.model;

public class InsufficientFundsException extends RuntimeException {
    private final String accountId;
    private final Double requestedAmount;
    private final Double availableBalance;

    public InsufficientFundsException(String message) {
        super(message);
        this.accountId = null;
        this.requestedAmount = null;
        this.availableBalance = null;
    }

    public InsufficientFundsException(String message, String accountId) {
        super(message);
        this.accountId = accountId;
        this.requestedAmount = null;
        this.availableBalance = null;
    }

    public InsufficientFundsException(String message, String accountId, Double requestedAmount, Double availableBalance) {
        super(message);
        this.accountId = accountId;
        this.requestedAmount = requestedAmount;
        this.availableBalance = availableBalance;
    }

    public InsufficientFundsException(String message, Throwable cause) {
        super(message, cause);
        this.accountId = null;
        this.requestedAmount = null;
        this.availableBalance = null;
    }

    public String getAccountId() {
        return accountId;
    }

    public Double getRequestedAmount() {
        return requestedAmount;
    }

    public Double getAvailableBalance() {
        return availableBalance;
    }
}
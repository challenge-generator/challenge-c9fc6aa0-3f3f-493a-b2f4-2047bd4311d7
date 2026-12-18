package domain.model;

public class InvalidAmountException extends RuntimeException {
    private final Double amount;

    public InvalidAmountException(String message) {
        super(message);
        this.amount = null;
    }

    public InvalidAmountException(String message, Double amount) {
        super(message);
        this.amount = amount;
    }

    public InvalidAmountException(String message, Throwable cause) {
        super(message, cause);
        this.amount = null;
    }

    public InvalidAmountException(String message, Double amount, Throwable cause) {
        super(message, cause);
        this.amount = amount;
    }

    public Double getAmount() {
        return amount;
    }
}
package kata.exceptions;

import java.math.BigDecimal;

public class InvalidAmountException extends RuntimeException {

    private static final String MESSAGE = "Invalid amount - %s must be greater than zero";

    public InvalidAmountException(BigDecimal amount) {
        super(MESSAGE.formatted(amount));
    }
}

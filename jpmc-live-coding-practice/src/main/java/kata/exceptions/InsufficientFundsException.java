package kata.exceptions;

import java.math.BigDecimal;

public class InsufficientFundsException extends RuntimeException {

    private static final String MESSAGE = "The current balance %s is smaller than the withdrawal amount %s. No overdraft will be made.";

    public InsufficientFundsException(BigDecimal currentBalance, BigDecimal withdrawAmount) {
        super(MESSAGE.formatted(currentBalance,  withdrawAmount));
    }
}

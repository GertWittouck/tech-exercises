package kata.exceptions;

import java.math.BigDecimal;

public class InvalidExpectedDecimalsException extends RuntimeException {

    private static final String MESSAGE = "The amount %s has an invalid precision. Only 2 decimals are supported.";

    public InvalidExpectedDecimalsException(BigDecimal amount) {
        super(MESSAGE.formatted(amount));
    }
}

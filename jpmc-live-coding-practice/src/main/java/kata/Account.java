package kata;

import kata.exceptions.InvalidAmountException;
import kata.exceptions.InsufficientFundsException;
import kata.exceptions.InvalidExpectedDecimalsException;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Currency;

public class Account {

    private BigDecimal balance;
    private final Currency currency;

    public Account() {
        this.balance = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        this.currency = Currency.getInstance("GBP");
    }

    public Currency getCurrency() {
        return currency;
    }

    public void deposit(BigDecimal depositAmount) {
        validateAmountGreaterThanZero(depositAmount);
        BigDecimal normalisedAmount = validateAmountDecimals(depositAmount);
        balance = balance.add(normalisedAmount);
    }

    public void withdraw(BigDecimal withdrawAmount) {
        validateAmountGreaterThanZero(withdrawAmount);
        BigDecimal normalisedAmount = validateAmountDecimals(withdrawAmount);
        validateWithdrawal(normalisedAmount);
        balance = balance.subtract(normalisedAmount);
    }

    private static void validateAmountGreaterThanZero(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException(amount);
        }
    }

    private static BigDecimal validateAmountDecimals(BigDecimal amount) {
        if (amount.scale() > 2) {
            throw new InvalidExpectedDecimalsException(amount);
        }
        return amount.setScale(2, RoundingMode.HALF_UP);
    }

    private void validateWithdrawal(BigDecimal withdrawAmount) {
        if (withdrawAmount.compareTo(balance) > 0) {
            throw new InsufficientFundsException(balance, withdrawAmount);
        }
    }

    public BigDecimal balance() {
        return balance;
    }
}

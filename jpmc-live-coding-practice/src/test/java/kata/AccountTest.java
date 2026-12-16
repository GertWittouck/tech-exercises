package kata;

import kata.exceptions.InvalidAmountException;
import kata.exceptions.InsufficientFundsException;
import kata.exceptions.InvalidExpectedDecimalsException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.math.BigDecimal;
import java.math.RoundingMode;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class AccountTest {

    @Test
    public void testAccountBalanceWithZeroStartingBalanceAfterDepositAndWithdrawal() {
        BigDecimal depositAmount = new BigDecimal("100.00");
        BigDecimal withdrawAmount = new BigDecimal("45.50");

        Account account = new Account();

        account.deposit(depositAmount);
        account.withdraw(withdrawAmount);

        BigDecimal currentBalance = account.balance();

        assertThat(currentBalance)
                .isNotNull()
                .isEqualTo(new BigDecimal("54.50"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"0.00", "-50.00"})
    public void testAccountBalanceWithDepositZeroOrNegativeAmount(String depositAmountValue) {
        Account account = new Account();
        BigDecimal depositAmount = new BigDecimal(depositAmountValue);
        assertThrows(InvalidAmountException.class, () -> account.deposit(depositAmount));
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "-50"})
    public void testAccountBalanceWithWithdrawZeroOrNegativeAmount(String withdrawAmountValue) {
        Account account = new Account();
        BigDecimal withdrawnAmount = new BigDecimal(withdrawAmountValue);
        assertThrows(InvalidAmountException.class, () -> account.withdraw(withdrawnAmount));
    }

    @Test
    public void testAccountBalanceWithDepositNullAmount() {
        Account account = new Account();
        assertThrows(InvalidAmountException.class, () -> account.deposit(null));
    }

    @Test
    public void testAccountBalanceWithWithdrawNullAmount() {
        Account account = new Account();
        assertThrows(InvalidAmountException.class, () -> account.withdraw(null));
    }

    @Test
    public void testAccountBalanceWithWithdrawAmountGreaterThanCurrentBalance() {
        Account account = new Account();
        BigDecimal withdrawAmount = new BigDecimal("45.50");
        assertThrows(InsufficientFundsException.class, () -> account.withdraw(withdrawAmount));
        assertThat(account.balance()).isEqualTo(BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP));
    }

    @Test
    public void testAccountBalanceWithWithdrawAmountTakingBalanceToZero() {
        Account account = new Account();
        BigDecimal amount = new BigDecimal("100");

        account.deposit(amount);
        account.withdraw(amount);

        assertThat(account.balance()).isEqualTo(BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP));
    }

    @Test
    public void testAccountBalanceRejectDepositAmountsWithMoreThanTwoDecimals() {
        Account account = new Account();

        BigDecimal depositAmount = new BigDecimal("100.005");
        assertThrows(InvalidExpectedDecimalsException.class, () -> account.deposit(depositAmount));
    }

    @Test
    public void testAccountBalanceRejectWithdrawAmountsWithMoreThanTwoDecimals() {
        Account account = new Account();

        BigDecimal depositAmount = new BigDecimal("100.00");
        account.deposit(depositAmount);

        BigDecimal withdrawAmount = new BigDecimal("45.555");
        assertThrows(InvalidExpectedDecimalsException.class, () -> account.withdraw(withdrawAmount));
    }
}

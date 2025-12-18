package domain;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class DomainTest {

    @Test
    void bank_shouldStoreName() {
        Bank bank = new Bank("MonoBank");
        assertEquals("MonoBank", bank.getName());
        assertNotNull(bank.getId());
    }

    @Test
    void savingsDeposit_shouldAllowEarlyWithdrawalAndTopUp() {
        Bank bank = new Bank("TestBank");
        DepositProduct deposit = new SavingsDeposit(
                bank, "Savings+", Currency.UAH, 6, new BigDecimal("0.12")
        );

        assertTrue(deposit.allowsEarlyWithdrawal());
        assertTrue(deposit.allowsTopUp());
        assertEquals("Savings deposit", deposit.getType());
    }

    @Test
    void fixedDeposit_shouldNotAllowEarlyWithdrawal() {
        Bank bank = new Bank("PrivatBank");
        DepositProduct deposit = new FixedTermDeposit(
                bank, "Fix", Currency.UAH, 12, new BigDecimal("0.15")
        );

        assertFalse(deposit.allowsEarlyWithdrawal());
        assertFalse(deposit.allowsTopUp());
        assertEquals("Fixed-term deposit", deposit.getType());
    }

    @Test
    void toString_shouldNotBeEmpty() {
        Bank bank = new Bank("TestBank");
        DepositProduct deposit = new FixedTermDeposit(
                bank, "Fix", Currency.UAH, 12, new BigDecimal("0.15")
        );

        assertFalse(deposit.toString().isEmpty());
    }
}


package service;

import org.junit.jupiter.api.Test;
import domain.*;
import repository.DepositRepository;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class DepositServiceTest {

    @Test
    void addDeposit_and_getAll_shouldWork() {
        DepositRepository repo = new DepositRepository();
        DepositService service = new DepositService(repo);

        Bank bank = new Bank("TestBank");
        DepositProduct deposit = new SavingsDeposit(
                bank, "Save", Currency.UAH, 6, new BigDecimal("0.10")
        );

        service.addDeposit(deposit);

        assertEquals(1, service.getAll().size());
        assertEquals("Save", service.getAll().get(0).getName());
    }

    @Test
    void sortByRate_shouldSort() {
        DepositRepository repo = new DepositRepository();
        DepositService service = new DepositService(repo);

        Bank bank = new Bank("TestBank");

        service.addDeposit(new FixedTermDeposit(bank, "Low", Currency.UAH, 12, new BigDecimal("0.10")));
        service.addDeposit(new FixedTermDeposit(bank, "High", Currency.UAH, 12, new BigDecimal("0.20")));

        service.sortByRate();

        assertEquals("High", service.getAll().get(0).getName());
    }
}

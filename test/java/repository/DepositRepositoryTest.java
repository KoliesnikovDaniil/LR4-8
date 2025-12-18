package repository;

import org.junit.jupiter.api.Test;
import domain.*;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DepositRepositoryTest {

    @Test
    void add_shouldIncreaseSize() {
        DepositRepository repo = new DepositRepository();

        Bank bank = new Bank("TestBank");
        DepositProduct deposit = new FixedTermDeposit(
                bank, "Fix12", Currency.UAH, 12, new BigDecimal("0.15")
        );

        repo.add(deposit);

        List<DepositProduct> all = repo.findAll();
        assertEquals(1, all.size());
        assertEquals("Fix12", all.get(0).getName());
    }
}


package domain;

import java.math.BigDecimal;
import java.util.UUID;

public abstract class DepositProduct {

    protected final UUID id;
    protected Bank bank;
    protected String name;
    protected Currency currency;
    protected int termMonths;
    protected BigDecimal annualRate;
    protected boolean allowsEarlyWithdrawal;
    protected boolean allowsTopUp;

    protected DepositProduct(Bank bank, String name) {
        this.id = UUID.randomUUID();
        this.bank = bank;
        this.name = name;
    }

    public UUID getId() {
        return id;
    }

    public Bank getBank() {
        return bank;
    }

    public String getName() {
        return name;
    }

    public Currency getCurrency() {
        return currency;
    }

    public int getTermMonths() {
        return termMonths;
    }

    public BigDecimal getAnnualRate() {
        return annualRate;
    }

    public boolean allowsEarlyWithdrawal() {
        return allowsEarlyWithdrawal;
    }

    public boolean allowsTopUp() {
        return allowsTopUp;
    }

    public abstract String getType();

    @Override
    public String toString() {
        return String.format(
                "%s | %s | %s | %d months | %.2f%% | early=%s | topUp=%s",
                bank.getName(),
                name,
                currency,
                termMonths,
                annualRate.multiply(BigDecimal.valueOf(100)),
                allowsEarlyWithdrawal,
                allowsTopUp
        );
    }
}


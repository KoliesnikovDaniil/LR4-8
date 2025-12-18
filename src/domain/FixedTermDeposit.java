package domain;

import java.math.BigDecimal;

public class FixedTermDeposit extends DepositProduct {

    public FixedTermDeposit(Bank bank, String name, Currency currency,
                            int termMonths, BigDecimal annualRate) {
        super(bank, name);
        this.currency = currency;
        this.termMonths = termMonths;
        this.annualRate = annualRate;
        this.allowsEarlyWithdrawal = false;
        this.allowsTopUp = false;
    }

    @Override
    public String getType() {
        return "Fixed-term deposit";
    }
}


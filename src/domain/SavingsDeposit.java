package domain;

import java.math.BigDecimal;

public class SavingsDeposit extends DepositProduct {

    public SavingsDeposit(Bank bank, String name, Currency currency,
                          int termMonths, BigDecimal annualRate) {
        super(bank, name);
        this.currency = currency;
        this.termMonths = termMonths;
        this.annualRate = annualRate;
        this.allowsEarlyWithdrawal = true;
        this.allowsTopUp = true;
    }

    @Override
    public String getType() {
        return "Savings deposit";
    }
}


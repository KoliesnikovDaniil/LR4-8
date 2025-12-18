package app;

import command.*;
import domain.*;
import repository.DepositRepository;
import service.DepositService;

import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {

        DepositRepository repository = new DepositRepository();
        DepositService service = new DepositService(repository);

        Bank bank1 = new Bank("PrivatBank");
        Bank bank2 = new Bank("MonoBank");

        service.addDeposit(new FixedTermDeposit(
                bank1, "Standard 12", Currency.UAH, 12, new BigDecimal("0.15")
        ));
        service.addDeposit(new SavingsDeposit(
                bank2, "Savings+", Currency.UAH, 6, new BigDecimal("0.12")
        ));

        Menu menu = new Menu();
        menu.add(1, new ListDepositsCommand(service));
        menu.add(2, new SortDepositsCommand(service));
        menu.add(0, new ExitCommand(menu::stop));

        menu.run();
    }
}


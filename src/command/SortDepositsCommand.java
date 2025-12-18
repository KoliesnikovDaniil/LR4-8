package command;

import service.DepositService;

public class SortDepositsCommand implements Command {

    private final DepositService service;

    public SortDepositsCommand(DepositService service) {
        this.service = service;
    }

    @Override
    public String getName() {
        return "Sort deposits by interest rate";
    }

    @Override
    public void execute() {
        service.sortByRate();
        System.out.println("Deposits sorted by rate.");
    }
}


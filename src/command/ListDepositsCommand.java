package command;

import service.DepositService;

public class ListDepositsCommand implements Command {

    private final DepositService service;

    public ListDepositsCommand(DepositService service) {
        this.service = service;
    }

    @Override
    public String getName() {
        return "Show all deposits";
    }

    @Override
    public void execute() {
        service.getAll().forEach(System.out::println);
    }
}


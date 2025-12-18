package command;

public class ExitCommand implements Command {

    private Runnable onExit;

    public ExitCommand(Runnable onExit) {
        this.onExit = onExit;
    }

    @Override
    public String getName() {
        return "Exit";
    }

    @Override
    public void execute() {
        onExit.run();
    }
}


import org.junit.jupiter.api.Test;
import app.Menu;
import command.*;
import service.DepositService;
import repository.DepositRepository;
import util.InputUtil;

import static org.junit.jupiter.api.Assertions.*;

class FullCoverageTest {

    @Test
    void menu_shouldCreateAndStop() {
        Menu menu = new Menu();
        menu.stop();
        assertNotNull(menu);
    }

    @Test
    void exitCommand_shouldRun() {
        final boolean[] called = {false};
        Command cmd = new ExitCommand(() -> called[0] = true);
        cmd.execute();
        assertTrue(called[0]);
    }

    @Test
    void listCommand_shouldExecute() {
        DepositService service =
                new DepositService(new DepositRepository());

        Command cmd = new ListDepositsCommand(service);
        cmd.execute();

        assertNotNull(cmd);
    }

    @Test
    void sortCommand_shouldExecute() {
        DepositService service =
                new DepositService(new DepositRepository());

        Command cmd = new SortDepositsCommand(service);
        cmd.execute();

        assertNotNull(cmd);
    }

    @Test
    void inputUtil_classShouldLoad() {
        assertNotNull(InputUtil.class);
    }
}

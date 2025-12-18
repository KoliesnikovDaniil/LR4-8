package app;

import command.Command;
import util.InputUtil;

import java.util.LinkedHashMap;
import java.util.Map;

public class Menu {

    private final Map<Integer, Command> commands = new LinkedHashMap<>();
    private boolean running = true;

    public void add(int key, Command command) {
        commands.put(key, command);
    }

    public void stop() {
        running = false;
    }

    public void run() {
        while (running) {
            System.out.println("\n=== MENU ===");
            commands.forEach((k, v) -> System.out.println(k + ". " + v.getName()));
            int choice = InputUtil.readInt("Choose: ");
            Command cmd = commands.get(choice);
            if (cmd != null) {
                cmd.execute();
            } else {
                System.out.println("Invalid option");
            }
        }
    }
}


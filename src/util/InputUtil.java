package util;

import java.util.Scanner;

public class InputUtil {

    private InputUtil() {}

    public static int readInt(String msg) {
        System.out.print(msg);
        Scanner scanner = new Scanner(System.in); // НЕ static final
        return Integer.parseInt(scanner.nextLine());
    }
}



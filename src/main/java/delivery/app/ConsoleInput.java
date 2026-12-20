package delivery.app;

import java.util.Scanner;
import java.util.InputMismatchException;

public class ConsoleInput {
    public static int readMenuChoice(Scanner scanner) {
        while (true) {
            try {
                return scanner.nextInt();
            } catch (InputMismatchException e) {
                scanner.next();
                System.out.print("Повторите ввод: ");
            }
        }
    }

    public static double readPositiveNumber(Scanner scanner, String text) {
        System.out.print(text);
        while (true) {
            if (!(scanner.hasNextDouble())) {
                System.out.print("Нужно ввести число. Повторите ввод: ");
                scanner.next();
                continue;
            }
            double number = scanner.nextDouble();
            try {
                validatePositiveNumber(number);
                return number;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
    private static void validatePositiveNumber(double number) {
        if (number <= 0 || !Double.isFinite(number)) {
            throw new IllegalArgumentException("Число должно быть положительным и конечным");
        }
    }
}
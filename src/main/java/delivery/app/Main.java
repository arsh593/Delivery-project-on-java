package delivery.app;
import delivery.service.OrderService;

import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            OrderService orderService = new OrderService();
            ConsoleMenu.run(scanner, orderService);
        } catch (IOException e) {
            System.out.println("Ошибка загрузки заказов: " + e.getMessage());
        }
    }
}

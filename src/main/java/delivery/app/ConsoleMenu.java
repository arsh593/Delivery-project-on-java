package delivery.app;

import delivery.exception.CourierWeightLimitException;
import delivery.exception.OrderNotFoundException;
import delivery.model.*;
import delivery.service.OrderService;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class ConsoleMenu {
    public static void run(Scanner scanner, OrderService orderService) {

        while (true) {
            System.out.println("1. Оформить доставку");
            System.out.println("2. О программе");
            System.out.println("3. О разработчике");
            System.out.println("4. Показать доставки по стоимости");
            System.out.println("5. Найти заказ по номеру");
            System.out.println("0. Выход");

            System.out.print("Выберите пункт: ");

            int choice = ConsoleInput.readMenuChoice(scanner);

            if (choice == 0) {
                break;
            } else if (choice == 1) {
                chooseDelivery(scanner, orderService);
            } else if (choice == 2) {
                showInfo();
            } else if (choice == 3) {
                showDeveloper();
            } else if (choice == 4) {
                ArrayList<DeliveryReceipt> deliveries = orderService.getSortedOrders();

                if (deliveries.isEmpty()) {
                    System.out.println("Список заказов пуст.");
                    continue;
                }

                for (DeliveryReceipt delivery : deliveries) {
                    System.out.println("Заказ №" + delivery.orderNumber()
                            + " | " + delivery.description()
                            + " | Стоимость: " + delivery.price());
                }
            } else if (choice == 5) {
                System.out.print("Введите номер заказа:");
                int orderNumber = ConsoleInput.readMenuChoice(scanner);
                try {
                    DeliveryReceipt receipt = orderService.findOrder(orderNumber);
                    System.out.println("Заказ №" + receipt.orderNumber());
                    System.out.println("Описание: " + receipt.description());
                    System.out.println("Стоимость: " + receipt.price());
                } catch (OrderNotFoundException e) {
                    System.out.println(e.getMessage());
                }

            } else {
                System.out.println("Нет такого пункта.");
            }
        }
    }

    static void showInfo() {
        System.out.println("Программа для оформления доставок");
        System.out.println("Можно оформлять заказ выбирая его получение: курьер либо самовывоз");
        System.out.println("Заказ и его данные сохраняются в файле order.csv");
    }

    static void showDeveloper() {
        System.out.println("Разработчик - Артём Шалыминов");
    }

    static void chooseDelivery(Scanner scanner, OrderService orderService) {
        while (true) {
            System.out.println("Выберите как хотите оформить заказ:");
            System.out.println("1. Курьер");
            System.out.println("2. Самовывоз");
            System.out.println("0. Назад в главное меню");

            System.out.print("Выберите пункт: ");

            int choice = ConsoleInput.readMenuChoice(scanner);

            if (choice == 0) {
                break;
            }

            DeliveryType type;

            if (choice == 1) {
                type = DeliveryType.COURIER;
            } else if (choice == 2) {
                type = DeliveryType.PICKUP;
            } else {
                System.out.println("Нет такого пункта");
                continue;
            }
            try {
                switch (type) {
                    case DeliveryType.COURIER -> {
                        double distanceKm = ConsoleInput.readPositiveNumber(scanner, "Введите расстояние в км: ");
                        double weightKg = ConsoleInput.readPositiveNumber(scanner, "ведите вес посылки в кг: ");

                        Delivery first = new CourierDelivery(distanceKm, weightKg);
                        orderService.addOrder(type, first);
                        System.out.println("Стоимость доставки: " + first.calculatePrice());
                    }
                    case DeliveryType.PICKUP -> {
                        Delivery second = new PickupDelivery("ул. Ленина, 10");
                        orderService.addOrder(type, second);
                        System.out.println(second);
                        System.out.println("Стоимость самовывоза: " + second.calculatePrice());
                    }
                }
            } catch (CourierWeightLimitException e) {
                System.out.println(e.getMessage());
                continue;
            } catch (IOException e) {
                System.out.println("Ошибка сохранения заказа: " + e.getMessage());
            }
            break;
        }
    }
}
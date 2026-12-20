package delivery.service;

import delivery.exception.OrderNotFoundException;
import delivery.model.Delivery;
import delivery.model.DeliveryReceipt;
import delivery.model.DeliveryType;

import java.util.ArrayList;
import java.util.Collections;

import delivery.repository.OrderRepository;
import java.io.IOException;

public class OrderService {
    private final ArrayList<DeliveryReceipt> deliveries = new ArrayList<>();
    private int nextOrderNumber = 1;
    private final OrderRepository repository = new OrderRepository();

    public OrderService() throws IOException {
        deliveries.addAll(repository.loadOrders());

        for (DeliveryReceipt delivery : deliveries) {
            if (delivery.orderNumber() >= nextOrderNumber) {
                nextOrderNumber = delivery.orderNumber() + 1;
            }
        }
    }
    public void addOrder(DeliveryType type, Delivery delivery) throws IOException {
        DeliveryReceipt receipt = new DeliveryReceipt(
                nextOrderNumber,
                type,
                delivery.toString(),
                delivery.calculatePrice()
        );
        ArrayList<DeliveryReceipt> updateOrders = new ArrayList<>(deliveries);
        updateOrders.add(receipt);

        repository.saveOrders(updateOrders);

        deliveries.add(receipt);
        nextOrderNumber++;
    }

    public ArrayList<DeliveryReceipt> getSortedOrders() {
        ArrayList<DeliveryReceipt> sortedOrders = new ArrayList<>(deliveries);
        Collections.sort(sortedOrders);
        return sortedOrders;
    }

    public DeliveryReceipt findOrder(int orderNumber) throws OrderNotFoundException {
        for (DeliveryReceipt delivery : deliveries) {
            if (delivery.orderNumber() == orderNumber) {
                return delivery;
            }
        }
        throw new OrderNotFoundException("Заказ №" + orderNumber + " не найден.");
    }
}
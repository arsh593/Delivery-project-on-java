package delivery.model;

public record DeliveryReceipt(int orderNumber, DeliveryType type, String description, double price)
        implements Comparable<DeliveryReceipt> {

    public int compareTo(DeliveryReceipt other) {
        return Double.compare(this.price(), other.price());
    }
}
package delivery.model;

public abstract class Delivery implements Comparable<Delivery> {
    public abstract double calculatePrice();

    @Override
    public int compareTo(Delivery other) {
        return Double.compare(this.calculatePrice(), other.calculatePrice());
    }

}
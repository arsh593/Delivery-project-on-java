package delivery.model;
import delivery.exception.CourierWeightLimitException;
import java.util.Objects;

public class CourierDelivery extends Delivery {
    private double distanceKm;
    private double weightKg;

    public CourierDelivery(double distanceKm, double weightKg) {
        if (distanceKm <= 0 || weightKg <= 0) {
            throw new IllegalArgumentException("Значения должны быть больше нуля.");
        }

        if (weightKg > 20) {
            throw new CourierWeightLimitException("Вес посылки не должен превышать 20 кгю.");
        }

        this.distanceKm = distanceKm;
        this.weightKg = weightKg;
    }

    @Override
    public double calculatePrice() {
        return 100 + distanceKm * 20 + weightKg * 10;
    }

    @Override
    public String toString() {
        return "Курьер: расстояние " + distanceKm + "км, вес " + weightKg + "кг";
    }

    @Override
    public boolean equals(Object other) {
        if (!(other instanceof CourierDelivery courier)) {
            return false;
        }

        return Double.compare(this.distanceKm, courier.distanceKm) == 0
                && Double.compare(this.weightKg, courier.weightKg) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(distanceKm, weightKg);
    }
}
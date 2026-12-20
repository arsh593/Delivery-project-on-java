package delivery.model;

import java.util.Objects;

public class PickupDelivery extends Delivery {
     private String pickupAddress;

     public PickupDelivery(String pickupAddress) {
         if (pickupAddress == null || pickupAddress.isBlank()) {
             throw new IllegalArgumentException("Должен быть введен адрес.");
         }
         this.pickupAddress = pickupAddress;
     }

    @Override
    public double calculatePrice() {
        return 50.0;
    }

    @Override
    public String toString() {
         return "Самовывоз, адрес пункта: " + pickupAddress;
    }

    @Override
    public boolean equals(Object other) {
         if (!(other instanceof PickupDelivery pickup)) {
             return false;
         }

         return this.pickupAddress.equals(pickup.pickupAddress);
    }

    @Override
    public int hashCode() {
         return Objects.hash(pickupAddress);
    }
}
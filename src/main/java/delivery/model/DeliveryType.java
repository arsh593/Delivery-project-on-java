package delivery.model;

public enum DeliveryType {
    COURIER("Курьер"),
    PICKUP("Самовывоз");

    private final String type;

    DeliveryType(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }
}
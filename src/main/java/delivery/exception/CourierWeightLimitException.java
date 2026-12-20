package delivery.exception;

public class CourierWeightLimitException extends RuntimeException{
    public CourierWeightLimitException(String message) {
        super(message);
    }
}

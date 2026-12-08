package delivery.model;

public class StandardDelivery extends Delivery {

    public StandardDelivery(double weight, double distance) {
        super(weight, distance);
    }

    public StandardDelivery(DeliveryParameters parameters) {
        super(parameters);
    }

    @Override
    public DeliveryType getType() {
        return DeliveryType.STANDARD;
    }

    @Override
    public double calculateCost() {
        return baseCost();
    }
}
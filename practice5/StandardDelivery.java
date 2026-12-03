package practice5;

public class StandardDelivery extends Delivery {

    public StandardDelivery(double weight, double distance) {
        super(weight, distance);
    }

    @Override
    public double calculateCost() {
        return baseCost();
    }
}
package delivery.model;

public class ExpressDelivery extends Delivery {
    private final double extraCharge;

    public ExpressDelivery(
            double weight,
            double distance,
            double extraCharge
    ) {
        super(weight, distance);

        if (!Double.isFinite(extraCharge) || extraCharge < 0) {
            throw new IllegalArgumentException(
                    "Доплата должна быть конечным неотрицательным числом"
            );
        }

        this.extraCharge = extraCharge;
    }

    public ExpressDelivery(DeliveryParameters parameters, double extraCharge) {
        super(parameters);
        if (!Double.isFinite(extraCharge) || extraCharge < 0) {
            throw new IllegalArgumentException("Доплата должна быть конечным неотрицательным числом");
        }
        this.extraCharge = extraCharge;
    }

    @Override
    public DeliveryType getType() {
        return DeliveryType.EXPRESS;
    }

    @Override
    public double calculateCost() {
        return baseCost() + extraCharge;
    }
}
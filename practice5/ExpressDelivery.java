package practice5;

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

    @Override
    public double calculateCost() {
        return baseCost() + extraCharge;
    }
}
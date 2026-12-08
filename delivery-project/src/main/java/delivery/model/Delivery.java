package delivery.model;

public abstract class Delivery implements Comparable<Delivery> {
    private final DeliveryParameters parameters;

    protected Delivery(double weight, double distance) {
        this(new DeliveryParameters(weight, distance));
    }

    protected Delivery(DeliveryParameters parameters) {
        this.parameters = java.util.Objects.requireNonNull(parameters, "Параметры обязательны");
    }

    public final DeliveryParameters getParameters() {
        return parameters;
    }

    public abstract DeliveryType getType();

    protected final double baseCost() {
        return 150 + parameters.weight() * 30 + parameters.distance() * 5;
    }

    public abstract double calculateCost();

    @Override
    public int compareTo(Delivery other) {
        return Double.compare(
                this.calculateCost(),
                other.calculateCost()
        );
    }

    @Override
    public String toString() {
        return getType().toString()
                + ", вес: " + parameters.weight() + " кг"
                + ", расстояние: " + parameters.distance() + " км"
                + ", стоимость: "
                + String.format("%.2f", calculateCost()) + " руб.";
    }
}
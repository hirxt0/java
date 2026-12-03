package practice5;

public abstract class Delivery implements Comparable<Delivery> {
    private final double weight;
    private final double distance;

    protected Delivery(double weight, double distance) {
        if (!Double.isFinite(weight) || weight <= 0) {
            throw new IllegalArgumentException(
                    "Вес должен быть конечным числом больше нуля"
            );
        }

        if (!Double.isFinite(distance) || distance <= 0) {
            throw new IllegalArgumentException(
                    "Расстояние должно быть конечным числом больше нуля"
            );
        }

        this.weight = weight;
        this.distance = distance;
    }

    protected final double baseCost() {
        return 150 + weight * 30 + distance * 5;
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
        return getClass().getSimpleName()
                + ", вес: " + weight + " кг"
                + ", расстояние: " + distance + " км"
                + ", стоимость: "
                + String.format("%.2f", calculateCost()) + " руб.";
    }
}
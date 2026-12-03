package practice5;

// Record наследуется от java.lang.Record и является final.
// Может реализовать интерфейс, но не может расширять другой класс.
public record DeliveryParameters(double weight, double distance)
        implements Comparable<DeliveryParameters> {

    public DeliveryParameters {
        if (!Double.isFinite(weight) || weight <= 0) {
            throw new IllegalArgumentException("Вес должен быть конечным числом больше нуля");
        }
        if (!Double.isFinite(distance) || distance <= 0) {
            throw new IllegalArgumentException("Расстояние должно быть конечным числом больше нуля");
        }
    }

    @Override
    public int compareTo(DeliveryParameters other) {
        int result = Double.compare(weight, other.weight);
        if (result != 0) {
            return result;
        }
        return Double.compare(distance, other.distance);
    }
}

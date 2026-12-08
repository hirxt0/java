package delivery.model;

public enum DeliveryType {
    STANDARD("Обычная доставка", 0),
    EXPRESS("Срочная доставка", 200);

    private final String title;
    private final double extraCharge;

    DeliveryType(String title, double extraCharge) {
        this.title = title;
        this.extraCharge = extraCharge;
    }

    public double getExtraCharge() {
        return extraCharge;
    }

    @Override
    public String toString() {
        return title;
    }
}

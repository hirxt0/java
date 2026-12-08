package delivery.model;

public final class DeliveryOrder {
    private final int number;
    private final Delivery delivery;

    public DeliveryOrder(int number, Delivery delivery) {
        this.number = number;
        this.delivery = delivery;
    }

    public Delivery getDelivery() {
        return delivery;
    }

    @Override
    public String toString() {
        return "№" + number + " — " + delivery;
    }
}

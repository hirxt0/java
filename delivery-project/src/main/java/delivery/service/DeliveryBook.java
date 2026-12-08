package delivery.service;

import delivery.exception.InvalidDeliveryFileException;
import delivery.model.Delivery;
import delivery.model.DeliveryOrder;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public final class DeliveryBook {
    private final DeliveryCsv storage;
    private final List<DeliveryOrder> orders;

    public DeliveryBook(DeliveryCsv storage) throws IOException, InvalidDeliveryFileException {
        this.storage = storage;
        this.orders = new ArrayList<>(storage.load());
    }

    public DeliveryOrder add(Delivery delivery) throws IOException {
        DeliveryOrder order = new DeliveryOrder(orders.size() + 1, delivery);
        List<DeliveryOrder> updatedOrders = new ArrayList<>(orders);
        updatedOrders.add(order);
        storage.save(updatedOrders);
        orders.add(order);
        return order;
    }

    public List<DeliveryOrder> getOrders() {
        return List.copyOf(orders);
    }
}

package delivery.service;

import delivery.exception.DeliveryCostException;
import delivery.model.Delivery;
import delivery.model.DeliveryParameters;
import delivery.model.DeliveryType;
import delivery.model.ExpressDelivery;
import delivery.model.StandardDelivery;

public final class DeliveryFactory {
    public Delivery create(DeliveryType type, DeliveryParameters parameters) {
        Delivery delivery = switch (type) {
            case STANDARD -> new StandardDelivery(parameters);
            case EXPRESS -> new ExpressDelivery(parameters, type.getExtraCharge());
        };
        if (!Double.isFinite(delivery.calculateCost())) {
            throw new DeliveryCostException();
        }
        return delivery;
    }
}

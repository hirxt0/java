package delivery.service;

import delivery.model.DeliveryOrder;
import delivery.model.DeliveryParameters;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public final class DeliveryReport {
    public List<DeliveryOrder> sortedByCost(List<DeliveryOrder> orders) {
        List<DeliveryOrder> sorted = new ArrayList<>(orders);
        sorted.sort(Comparator.comparing(DeliveryOrder::getDelivery));
        return sorted;
    }

    public List<DeliveryParameters> sortedParameters(List<DeliveryOrder> orders) {
        List<DeliveryParameters> parameters = new ArrayList<>();
        for (DeliveryOrder order : orders) {
            parameters.add(order.getDelivery().getParameters());
        }
        parameters.sort(null);
        return parameters;
    }

    public double totalCost(List<DeliveryOrder> orders) {
        double total = 0;
        for (DeliveryOrder order : orders) {
            total += order.getDelivery().calculateCost();
        }
        return total;
    }
}

package delivery.service;

import delivery.exception.DeliveryCostException;
import delivery.exception.InvalidDeliveryFileException;
import delivery.model.Delivery;
import delivery.model.DeliveryOrder;
import delivery.model.DeliveryParameters;
import delivery.model.DeliveryType;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVPrinter;
import org.apache.commons.csv.CSVRecord;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;

public final class DeliveryCsv {
    private final Path file;
    private final DeliveryFactory factory = new DeliveryFactory();

    public DeliveryCsv(Path file) {
        this.file = file.toAbsolutePath();
    }

    public List<DeliveryOrder> load() throws IOException, InvalidDeliveryFileException {
        List<DeliveryOrder> orders = new ArrayList<>();
        try (var reader = Files.newBufferedReader(file);
             CSVParser parser = CSVFormat.DEFAULT.parse(reader)) {
            for (CSVRecord row : parser) {
                Delivery delivery = readDelivery(row);
                orders.add(new DeliveryOrder(orders.size() + 1, delivery));
            }
        } catch (NoSuchFileException e) {
            return List.of();
        } catch (UncheckedIOException e) {
            throw e.getCause();
        }
        return orders;
    }

    private Delivery readDelivery(CSVRecord row) throws InvalidDeliveryFileException {
        try {
            if (row.size() != 3) {
                throw new IllegalArgumentException("ожидались вид, вес и расстояние");
            }
            DeliveryType type = DeliveryType.valueOf(row.get(0));
            double weight = Double.parseDouble(row.get(1));
            double distance = Double.parseDouble(row.get(2));
            return factory.create(type, new DeliveryParameters(weight, distance));
        } catch (IllegalArgumentException | DeliveryCostException e) {
            throw new InvalidDeliveryFileException(row.getRecordNumber(), e);
        }
    }

    public void save(List<DeliveryOrder> orders) throws IOException {
        Path temp = Files.createTempFile(file.getParent(), "deliveries-", ".tmp");
        try {
            try (var writer = Files.newBufferedWriter(temp);
                 CSVPrinter csv = new CSVPrinter(writer, CSVFormat.DEFAULT)) {
                for (DeliveryOrder order : orders) {
                    Delivery delivery = order.getDelivery();
                    DeliveryParameters parameters = delivery.getParameters();
                    csv.printRecord(delivery.getType().name(), parameters.weight(), parameters.distance());
                }
            }
            Files.move(temp, file, StandardCopyOption.REPLACE_EXISTING);
        } finally {
            Files.deleteIfExists(temp);
        }
    }
}

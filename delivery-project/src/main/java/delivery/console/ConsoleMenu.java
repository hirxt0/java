package delivery.console;

import delivery.exception.DeliveryCostException;
import delivery.model.Delivery;
import delivery.model.DeliveryOrder;
import delivery.model.DeliveryParameters;
import delivery.model.DeliveryType;
import delivery.service.DeliveryBook;
import delivery.service.DeliveryFactory;
import delivery.service.DeliveryReport;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

final class ConsoleMenu {
    private final ConsoleInput input;
    private final PrintWriter writer;
    private final DeliveryBook book;
    private final DeliveryFactory factory = new DeliveryFactory();
    private final DeliveryReport report = new DeliveryReport();

    ConsoleMenu(ConsoleInput input, PrintWriter writer, DeliveryBook book) {
        this.book = book;
        this.input = input;
        this.writer = writer;
    }

    void run() {
        boolean running = true;
        while (running) {
            printMenu();
            String choice = input.readLine("Выберите пункт.");
            if (choice == null) {
                break;
            }
            switch (choice) {
                case "1" -> running = addDelivery();
                case "2" -> printInfo();
                case "3" -> printReport();
                case "0" -> running = false;
                default -> writer.println("Нет такого пункта.");
            }
        }
        writer.println("Программа завершена.");
    }

    private void printMenu() {
        writer.println();
        writer.println("1. Рассчитать и добавить доставку");
        writer.println("2. Информация о тарифах");
        writer.println("3. Список доставок и итог");
        writer.println("0. Выход");
    }

    private boolean addDelivery() {
        Double weight = input.readPositive("Введите вес посылки в кг или «выход».");
        if (weight == null) {
            return false;
        }
        Double distance = input.readPositive("Введите расстояние в км или «выход».");
        if (distance == null) {
            return false;
        }
        DeliveryType type = input.readType();
        if (type == null) {
            return false;
        }

        try {
            Delivery delivery = factory.create(type, new DeliveryParameters(weight, distance));
            writer.println(book.add(delivery));
        } catch (DeliveryCostException e) {
            writer.println(e.getMessage());
        } catch (IOException e) {
            writer.println("Не удалось сохранить доставку: " + e.getMessage());
        }
        return true;
    }

    private void printInfo() {
        writer.println("Обычная доставка: 150 + вес × 30 + расстояние × 5.");
        writer.printf("Доплата за срочную доставку: %.2f руб.%n",
                DeliveryType.EXPRESS.getExtraCharge());
    }

    private void printReport() {
        List<DeliveryOrder> orders = book.getOrders();
        if (orders.isEmpty()) {
            writer.println("Список доставок пуст.");
            return;
        }
        writer.println("Доставки по возрастанию стоимости:");
        for (DeliveryOrder order : report.sortedByCost(orders)) {
            writer.println(order);
        }
        writer.println("Параметры по весу, затем по расстоянию:");
        for (DeliveryParameters parameters : report.sortedParameters(orders)) {
            writer.println(parameters);
        }
        writer.printf("Общая стоимость: %.2f руб.%n", report.totalCost(orders));
    }
}

package delivery.console;

import delivery.exception.InvalidDeliveryFileException;
import delivery.service.DeliveryBook;
import delivery.service.DeliveryCsv;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Path;
import java.util.Scanner;

public final class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            PrintWriter writer = new PrintWriter(System.out, true);
            ConsoleInput input = new ConsoleInput(scanner, writer);
            try {
                DeliveryBook book = new DeliveryBook(new DeliveryCsv(Path.of("deliveries.csv")));
                new ConsoleMenu(input, writer, book).run();
            } catch (InvalidDeliveryFileException | IOException e) {
                writer.println("Не удалось загрузить доставки: " + e.getMessage());
            }
        }
    }
}

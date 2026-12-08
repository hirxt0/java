package delivery.console;

import delivery.model.DeliveryType;

import java.io.PrintWriter;
import java.util.Scanner;

final class ConsoleInput {
    private final Scanner scanner;
    private final PrintWriter writer;

    ConsoleInput(Scanner scanner, PrintWriter writer) {
        this.scanner = scanner;
        this.writer = writer;
    }

    String readLine(String prompt) {
        writer.println(prompt);
        if (!scanner.hasNextLine()) {
            return null;
        }
        String text = scanner.nextLine().trim();
        return text.equalsIgnoreCase("выход") ? null : text;
    }

    Double readPositive(String prompt) {
        while (true) {
            String text = readLine(prompt);
            if (text == null) {
                return null;
            }
            try {
                double value = Double.parseDouble(text.replace(',', '.'));
                if (Double.isFinite(value) && value > 0) {
                    return value;
                }
            } catch (NumberFormatException e) {
            }
            writer.println("Введите конечное число больше нуля.");
        }
    }

    DeliveryType readType() {
        DeliveryType[] types = DeliveryType.values();
        while (true) {
            for (int i = 0; i < types.length; i++) {
                writer.printf("%d. %s (доплата %.2f руб.)%n",
                        i + 1, types[i], types[i].getExtraCharge());
            }
            String text = readLine("Выберите вид доставки или введите «выход».");
            if (text == null) {
                return null;
            }
            try {
                int choice = Integer.parseInt(text);
                if (choice >= 1 && choice <= types.length) {
                    return types[choice - 1];
                }
            } catch (NumberFormatException e) {
            }
            writer.println("Нет такого вида доставки.");
        }
    }
}

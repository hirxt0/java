package practice5;

import java.util.Arrays;
import java.util.Scanner;

public class Task4 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMenu();
            if (!scanner.hasNextLine()) {
                break;
            }
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> running = calculate(scanner);
                case "2" -> printInfo();
                case "3" -> demonstrateDeliveries();
                case "0", "выход" -> running = false;
                default -> System.out.println(
                        "Нет такого пункта"
                );
            }
        }

        System.out.println("Программа завершена.");
        scanner.close();
    }

    static void demonstrateDeliveries() {
        Delivery[] deliveries = {
            createDelivery(DeliveryType.STANDARD, new DeliveryParameters(2, 10)),
            createDelivery(DeliveryType.EXPRESS, new DeliveryParameters(2, 10)),
            createDelivery(DeliveryType.STANDARD, new DeliveryParameters(1, 5)),
            createDelivery(DeliveryType.EXPRESS, new DeliveryParameters(3, 20))
        };

        System.out.println("До сортировки:");

        for (Delivery delivery : deliveries) {
            System.out.println(delivery);
        }

        DeliveryParameters[] parameters = new DeliveryParameters[deliveries.length];
        for (int i = 0; i < deliveries.length; i++) {
            parameters[i] = deliveries[i].getParameters();
        }
        Arrays.sort(parameters);
        System.out.println("Параметры посылок по весу, затем по расстоянию:");
        for (DeliveryParameters item : parameters) {
            System.out.println(item);
        }

        Arrays.sort(deliveries);

        System.out.println();
        System.out.println("По возрастанию стоимости:");

        double totalCost = 0;

        for (Delivery delivery : deliveries) {
            System.out.println(delivery);
            totalCost += delivery.calculateCost();
        }

        System.out.printf("Общая стоимость: %.2f руб.%n", totalCost);
    }

    static void printMenu() {
        System.out.println();
        System.out.println("1 Рассчитать стоимость");
        System.out.println("2 Информация о программе");
        System.out.println("3 Демонстрация видов доставки и сортировки");
        System.out.println("0 Выход");
        System.out.print("Выберите пункт: ");
    }

    static boolean calculate(Scanner scanner) {
        DeliveryParameters parameters = readParameters(scanner);

        if (parameters == null) {
            return false;
        }

        DeliveryType type = readDeliveryType(scanner);
        if (type == null) {
            return false;
        }
        Delivery delivery = createDelivery(type, parameters);

        System.out.println(delivery);
        return true;
    }

    static DeliveryParameters readParameters(Scanner scanner) {

        Double weight = readPositiveDouble(
                scanner,
                "Введите вес посылки в кг или выход "
        );

        if (weight == null) {
            return null;
        }

        Double distance = readPositiveDouble(
                scanner,
                "Введите расстояние в км или выход "
        );

        if (distance == null) {
            return null;
        }

        return new DeliveryParameters(weight, distance);
    }

    static Double readPositiveDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.println(prompt);

            if (!scanner.hasNextLine()) {
                return null;
            }

            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("выход")) {
                return null;
            }

            try {
                double value = Double.parseDouble(
                        input.replace(',', '.')
                );

                if (isValidParameter(value)) {
                    return value;
                }

                System.out.println(
                        "Введите конечное число больше нуля"
                );
            } catch (NumberFormatException e) {
                System.out.println(
                        "Не удалось распознать число"
                );
            }
        }
    }

    static boolean isValidParameter(double value) {
        return Double.isFinite(value) && value > 0;
    }

    static DeliveryType readDeliveryType(Scanner scanner) {
        while (true) {
            DeliveryType[] types = DeliveryType.values();
            for (int i = 0; i < types.length; i++) {
                System.out.println((i + 1) + " " + types[i]
                        + ", доплата " + types[i].getExtraCharge() + " руб.");
            }
            System.out.println("Выберите вид доставки или введите выход");
            if (!scanner.hasNextLine()) {
                return null;
            }
            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("выход")) {
                return null;
            }
            try {
                int number = Integer.parseInt(input);
                if (number >= 1 && number <= types.length) {
                    return types[number - 1];
                }
            } catch (NumberFormatException e) {
                // Ниже выводим сообщение для неверного пункта.
            }
            System.out.println("Нет такого вида доставки. Повторите ввод.");
        }
    }

    static Delivery createDelivery(DeliveryType type, DeliveryParameters parameters) {
        return switch (type) {
            case STANDARD -> new StandardDelivery(parameters);
            case EXPRESS -> new ExpressDelivery(parameters, type.getExtraCharge());
        };
    }

    static void printInfo() {
        System.out.println("Программа рассчитывает стоимость доставки");
        System.out.println("Оформление 150 рублей");
        System.out.println("Вид доставки задаёт enum DeliveryType с названием и доплатой");
        System.out.println("Срочная доставка стоит на 200 рублей дороже обычной");
        System.out.println("Вес и расстояние хранятся в неизменяемой записи DeliveryParameters");
        System.out.println("Запись реализует Comparable: сортировка по весу, затем расстоянию");
        System.out.println("Record наследуется от java.lang.Record и не может иметь наследников");
        System.out.println("Для изменения веса или расстояния создаётся новая запись.");
        System.out.println("За каждый килограмм 30 рублей");
        System.out.println("За каждый километр 5 рублей");
        System.out.println("Вес и расстояние должны быть больше нуля");
        System.out.println("Дробные числа можно вводить через точку или запятую");
        System.out.println("Во время ввода параметров команда «выход» завершает программу");
    }
}
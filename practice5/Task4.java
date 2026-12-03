package practice5;

import java.util.Arrays;
import java.util.Scanner;

public class Task4 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> running = calculate(scanner);
                case "2" -> printInfo();
                case "3" -> printAuthor();
                case "4" -> demonstrateDeliveries();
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
            new StandardDelivery(2, 10),
            new ExpressDelivery(2, 10, 200),
            new StandardDelivery(1, 5),
            new ExpressDelivery(3, 20, 200)
        };

        System.out.println("До сортировки:");

        for (Delivery delivery : deliveries) {
            System.out.println(delivery);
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
        System.out.println("3 Информация о разработчике");
        System.out.println("4 Демонстрация видов доставки и сортировки");
        System.out.println("0 Выход");
        System.out.print("Выберите пункт: ");
    }

    static boolean calculate(Scanner scanner) {
        double[] parameters = readParameters(scanner);

        if (parameters == null) {
            return false;
        }

        Delivery delivery = new StandardDelivery(
                parameters[0],
                parameters[1]
        );

        System.out.println(delivery);
        return true;
    }

    static double[] readParameters(Scanner scanner) {
        double[] parameters = new double[2];

        Double weight = readPositiveDouble(
                scanner,
                "Введите вес посылки в кг или выход "
        );

        if (weight == null) {
            return null;
        }
        parameters[0] = weight;

        Double distance = readPositiveDouble(
                scanner,
                "Введите расстояние в км или выход "
        );

        if (distance == null) {
            return null;
        }
        parameters[1] = distance;

        return parameters;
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

    static double calculateCost(double[] parameters) {
        double weight = parameters[0];
        double distance = parameters[1];

        double baseCost = 150;
        double pricePerKg = 30;
        double pricePerKm = 5;

        return baseCost + weight * pricePerKg + distance * pricePerKm;
    }

    static void printResult(double[] parameters, double cost) {
        System.out.println();
        System.out.println("Вес посылки: " + parameters[0] + " кг");
        System.out.println("Расстояние: " + parameters[1] + " км");
        System.out.printf("Стоимость доставки: %.2f руб.%n", cost);
    }

    static void printInfo() {
        System.out.println("Программа рассчитывает стоимость доставки");
        System.out.println("Оформление 150 рублей");
        System.out.println("За каждый килограмм 30 рублей");
        System.out.println("За каждый километр 5 рублей");
        System.out.println("Вес и расстояние должны быть больше нуля.");
        System.out.println("Дробные числа можно вводить через точку или запятую");
        System.out.println("Во время ввода параметров команда «выход» завершает программу");
    }

    static void printAuthor() {
        System.out.println("Разработчик: Фамилия Имя");
        System.out.println("Группа: ...");
    }
}
package lab1;

import java.util.Scanner;

public class Task1Expression {

    public static void run(Scanner scanner) {
        System.out.println("--- Варіант 11, завдання 1: обчислення виразу ---");
        System.out.println("Вираз: a + (a + b - 1) / (a^2 + 2) - (a * b)^3");

        System.out.println("\n1) Вхідні дані дійсного типу, результат дійсного типу");
        double a1 = readDouble(scanner, "Введіть дійсне a: ");
        double b1 = readDouble(scanner, "Введіть дійсне b: ");
        double result1 = calculateDouble(a1, b1);
        System.out.printf("Результат: %.6f%n", result1);

        System.out.println("\n2) Вхідні дані цілого типу, результат дійсного типу");
        int a2 = readInt(scanner, "Введіть ціле a: ");
        int b2 = readInt(scanner, "Введіть ціле b: ");
        double result2 = calculateInt(a2, b2);
        System.out.printf("Результат: %.6f%n", result2);

        System.out.println("\n3) Вхідні дані дійсного типу, результат цілого типу");
        double a3 = readDouble(scanner, "Введіть дійсне a: ");
        double b3 = readDouble(scanner, "Введіть дійсне b: ");
        int result3 = calculateIntResult(a3, b3);
        System.out.println("Результат: " + result3);
    }

    public static double calculateDouble(double a, double b) {
        return a + (a + b - 1) / (a * a + 2) - Math.pow(a * b, 3);
    }

    public static double calculateInt(int a, int b) {
        return a + (double) (a + b - 1) / (a * a + 2) - Math.pow(a * b, 3);
    }

    public static int calculateIntResult(double a, double b) {
        return (int) calculateDouble(a, b);
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException e) {
                System.out.println("Помилка! Потрібно ввести ціле число.");
            }
        }
    }

    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim().replace(',', '.');
            try {
                return Double.parseDouble(value);
            } catch (NumberFormatException e) {
                System.out.println("Помилка! Потрібно ввести дійсне число.");
            }
        }
    }
}

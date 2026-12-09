package lab3.task2;

import java.util.Scanner;

public class Task2Runner {

    public static void run(Scanner scanner) {
        System.out.println("\n--- Завдання 2 (Варіант 2): абстрактний клас Body ---");

        int count = readPositiveInt(scanner, "Введіть кількість тіл для масиву: ");
        Body[] bodies = new Body[count];

        for (int i = 0; i < count; i++) {
            System.out.println("\nОберіть тіло #" + (i + 1) + ":");
            System.out.println("1 - Паралелепіпед");
            System.out.println("2 - Куля");
            int type = readInt(scanner, "Ваш вибір: ");

            switch (type) {
                case 1:
                    bodies[i] = new Parallelepiped(
                            readPositiveDouble(scanner, "Введіть сторону a: "),
                            readPositiveDouble(scanner, "Введіть сторону b: "),
                            readPositiveDouble(scanner, "Введіть сторону c: "));
                    break;
                case 2:
                    bodies[i] = new Ball(readPositiveDouble(scanner, "Введіть радіус кулі: "));
                    break;
                default:
                    System.out.println("Невірний вибір! Створено кулю з радіусом 1.");
                    bodies[i] = new Ball(1.0);
                    break;
            }
        }

        System.out.println("\n--- Розрахунки для масиву тіл ---");
        for (int i = 0; i < bodies.length; i++) {
            System.out.println("[" + (i + 1) + "] " + bodies[i]);
            System.out.printf("    Назва: %s | Площа поверхні: %.2f | Об'єм: %.2f%n",
                    bodies[i].getName(), bodies[i].surfaceArea(), bodies[i].volume());
        }

        System.out.println("\n--- Порівняння об'єктів через equals ---");
        boolean hasEqual = false;
        for (int i = 0; i < bodies.length; i++) {
            for (int j = i + 1; j < bodies.length; j++) {
                if (bodies[i].equals(bodies[j])) {
                    System.out.println("Тіло [" + (i + 1) + "] та тіло [" + (j + 1) + "] рівні");
                    hasEqual = true;
                }
            }
        }
        if (!hasEqual) {
            System.out.println("У масиві немає однакових тіл.");
        }
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Помилка! Потрібно ввести ціле число.");
            }
        }
    }

    private static int readPositiveInt(Scanner scanner, String prompt) {
        while (true) {
            int value = readInt(scanner, prompt);
            if (value > 0) {
                return value;
            }
            System.out.println("Значення має бути більшим за нуль.");
        }
    }

    private static double readPositiveDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
                if (value > 0) {
                    return value;
                }
                System.out.println("Значення має бути більшим за нуль.");
            } catch (NumberFormatException e) {
                System.out.println("Помилка! Потрібно ввести число.");
            }
        }
    }
}

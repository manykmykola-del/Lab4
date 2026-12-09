package lab3.main;

import lab3.task1.Task1Runner;
import lab3.task2.Task2Runner;
import lab3.task3.Task3Runner;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Лабораторна робота №3 ===");
            System.out.println("Варіанти: завдання 1 — 8, завдання 2 — 2, завдання 3 — 2");
            System.out.println("1 - Завдання 1 (ієрархія Місце → Область, Місто, Мегаполіс)");
            System.out.println("2 - Завдання 2 (абстрактний клас Body)");
            System.out.println("3 - Завдання 3 (інтерфейс BodyInterface)");
            System.out.println("0 - Вихід");
            System.out.print("Оберіть пункт меню: ");

            int choice = readInt(scanner);
            switch (choice) {
                case 1:
                    Task1Runner.run(scanner);
                    break;
                case 2:
                    Task2Runner.run(scanner);
                    break;
                case 3:
                    Task3Runner.run(scanner);
                    break;
                case 0:
                    System.out.println("Роботу завершено. До побачення!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Невірний вибір. Спробуйте ще раз.");
            }
        }
    }

    private static int readInt(Scanner scanner) {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Помилка! Введіть ціле число: ");
            }
        }
    }
}

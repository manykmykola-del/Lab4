package lab2;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Лабораторна робота №2 ===");
            System.out.println("Варіанти: завдання 1 — 8, завдання 2 — 5, завдання 3 — 3");
            System.out.println("1 - Завдання 1: клас Goods (товар)");
            System.out.println("2 - Завдання 2: клас Square (квадрат)");
            System.out.println("3 - Завдання 3: клас Calendar (календар)");
            System.out.println("0 - Вихід");
            System.out.print("Оберіть пункт меню: ");

            int choice = readInt(scanner);
            switch (choice) {
                case 1:
                    Task1GoodsDemo.run(scanner);
                    break;
                case 2:
                    Task2SquareDemo.run(scanner);
                    break;
                case 3:
                    Task3CalendarDemo.run(scanner);
                    break;
                case 0:
                    System.out.println("Роботу завершено.");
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

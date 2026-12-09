package lab1;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Лабораторна робота №1 (Варіант 11) ===");
            System.out.println("1 - Завдання 1: обчислити вираз трьома способами");
            System.out.println("2 - Завдання 2: об'єднання двох масивів");
            System.out.println("3 - Завдання 3: обробка квадратної матриці");
            System.out.println("4 - Завдання 4: слова в алфавітному порядку");
            System.out.println("0 - Вихід");
            System.out.print("Оберіть пункт меню: ");

            int choice = readInt(scanner);
            switch (choice) {
                case 1:
                    Task1Expression.run(scanner);
                    break;
                case 2:
                    Task2Arrays.run(scanner);
                    break;
                case 3:
                    Task3Matrices.run(scanner);
                    break;
                case 4:
                    Task4Strings.run(scanner);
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
            String value = scanner.nextLine().trim();
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException e) {
                System.out.print("Помилка! Введіть ціле число: ");
            }
        }
    }
}

package lab4;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Лабораторна робота №4 ===");
            System.out.println("Варіанти: завдання 1 — 13, завдання 2 — 6");
            System.out.println("1 - Завдання 1: підрахунок входжень слів у тексті");
            System.out.println("2 - Завдання 2: кожне слово з нового рядка");
            System.out.println("0 - Вихід");
            System.out.print("Оберіть пункт меню: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    Task1Words.run(scanner);
                    break;
                case "2":
                    Task2WordsPerLine.run(scanner);
                    break;
                case "0":
                    System.out.println("Роботу завершено.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Невірний вибір. Спробуйте ще раз.");
            }
        }
    }
}

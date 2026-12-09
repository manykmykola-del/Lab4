package lab2;

import java.util.Scanner;

public class Task2SquareDemo {

    public static void run(Scanner scanner) {
        System.out.println("--- Завдання 2 (Варіант 5): клас Square ---");

        double sideA = readPositiveDouble(scanner, "Введіть сторону першого квадрата: ");
        Square squareA = new Square(sideA);

        double sideB = readPositiveDouble(scanner, "Введіть сторону другого квадрата: ");
        Square squareB = new Square(sideB);

        Square copyOfA = new Square(squareA);

        System.out.println("\nСтворені об'єкти:");
        System.out.println("A: " + squareA);
        System.out.println("B: " + squareB);
        System.out.println("Копія A: " + copyOfA);

        System.out.println("\nПорівняння через equals:");
        System.out.println("A.equals(копія A): " + squareA.equals(copyOfA));
        System.out.println("A.equals(B): " + squareA.equals(squareB));

        double newSide = readPositiveDouble(scanner, "\nВведіть нову сторону для квадрата B: ");
        squareB.setSide(newSide);
        System.out.println("B після зміни сторони: " + squareB);

        Square[] squares = {squareA, squareB};
        System.out.printf("\nСумарна площа всіх квадратів: %.2f%n",
                Square.calculateTotalArea(squares));
        System.out.println("Кількість створених об'єктів Square: " + Square.getCreatedCount());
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

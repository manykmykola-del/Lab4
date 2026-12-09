package lab1;

import java.util.Scanner;

public class Task3Matrices {

    public static void run(Scanner scanner) {
        System.out.println("--- Варіант 11, завдання 3: обробка квадратної матриці ---");

        int n = readSize(scanner, "Введіть розмірність матриці n (1..20): ", 20);
        int[][] matrix = readMatrix(scanner, n);

        System.out.println("\nВведена матриця:");
        printMatrix(matrix);

        int bestColumn = findColumnWithMaxAbsSum(matrix);
        int minValue = findMinInColumn(matrix, bestColumn);
        long maxAbsSum = calculateColumnAbsSum(matrix, bestColumn);

        System.out.println("\nСуми модулів елементів стовпців:");
        for (int j = 0; j < n; j++) {
            System.out.println("Стовпець " + j + ": " + calculateColumnAbsSum(matrix, j));
        }
        System.out.println("\nСтовпець із найбільшою сумою модулів: " + bestColumn
                + " (сума = " + maxAbsSum + ")");
        System.out.println("Найменше значення в цьому стовпці: " + minValue);
    }

    public static int findColumnWithMaxAbsSum(int[][] matrix) {
        int bestColumn = 0;
        long bestSum = calculateColumnAbsSum(matrix, 0);
        for (int j = 1; j < matrix.length; j++) {
            long currentSum = calculateColumnAbsSum(matrix, j);
            if (currentSum > bestSum) {
                bestSum = currentSum;
                bestColumn = j;
            }
        }
        return bestColumn;
    }

    public static long calculateColumnAbsSum(int[][] matrix, int column) {
        long sum = 0;
        for (int[] row : matrix) {
            sum += Math.abs((long) row[column]);
        }
        return sum;
    }

    public static int findMinInColumn(int[][] matrix, int column) {
        int min = matrix[0][column];
        for (int i = 1; i < matrix.length; i++) {
            if (matrix[i][column] < min) {
                min = matrix[i][column];
            }
        }
        return min;
    }

    private static int[][] readMatrix(Scanner scanner, int n) {
        int[][] matrix = new int[n][n];
        System.out.println("Введіть елементи матриці порядково:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = readInt(scanner, "a[" + i + "][" + j + "] = ");
            }
        }
        return matrix;
    }

    private static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int value : row) {
                System.out.printf("%6d", value);
            }
            System.out.println();
        }
    }

    private static int readSize(Scanner scanner, String prompt, int max) {
        while (true) {
            int size = readInt(scanner, prompt);
            if (size >= 1 && size <= max) {
                return size;
            }
            System.out.println("Розмір має бути в діапазоні від 1 до " + max + ".");
        }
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
}

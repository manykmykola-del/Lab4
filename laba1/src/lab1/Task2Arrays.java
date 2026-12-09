package lab1;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class Task2Arrays {

    public static void run(Scanner scanner) {
        System.out.println("--- Варіант 11, завдання 2: об'єднання двох масивів ---");

        int n = readSize(scanner, "Введіть кількість елементів масиву A (1..500): ", 500);
        int[] arrayA = readArray(scanner, n, "A");

        int m = readSize(scanner, "Введіть кількість елементів масиву B (1..200): ", 200);
        int[] arrayB = readArray(scanner, m, "B");

        List<Integer> union = buildUnion(arrayA, arrayB);
        long sum = calculateSum(union);

        System.out.println("\nМасив A: " + arrayToString(arrayA));
        System.out.println("Масив B: " + arrayToString(arrayB));
        System.out.print("Елементи об'єднання A ∪ B (без повторень): ");
        for (int value : union) {
            System.out.print(value + " ");
        }
        System.out.println();
        System.out.println("Сума елементів об'єднання: " + sum);
    }

    public static List<Integer> buildUnion(int[] first, int[] second) {
        Set<Integer> unique = new LinkedHashSet<>();
        for (int value : first) {
            unique.add(value);
        }
        for (int value : second) {
            unique.add(value);
        }
        return new ArrayList<>(unique);
    }

    public static long calculateSum(List<Integer> values) {
        long sum = 0;
        for (int value : values) {
            sum += value;
        }
        return sum;
    }

    private static int[] readArray(Scanner scanner, int size, String name) {
        int[] array = new int[size];
        System.out.println("Введіть елементи масиву " + name + ":");
        for (int i = 0; i < size; i++) {
            array[i] = readInt(scanner, name + "[" + i + "] = ");
        }
        return array;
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

    private static String arrayToString(int[] array) {
        StringBuilder builder = new StringBuilder("[");
        for (int i = 0; i < array.length; i++) {
            builder.append(array[i]);
            if (i < array.length - 1) {
                builder.append(", ");
            }
        }
        return builder.append("]").toString();
    }
}

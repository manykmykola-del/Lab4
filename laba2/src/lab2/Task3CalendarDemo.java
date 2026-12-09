package lab2;

import java.util.Scanner;

public class Task3CalendarDemo {

    public static void run(Scanner scanner) {
        System.out.println("--- Завдання 3 (Варіант 3): клас Calendar ---");

        Calendar calendarA = readCalendar(scanner, "першої дати");

        System.out.println();
        Calendar calendarB = readCalendar(scanner, "другої дати");

        Calendar copyOfA = new Calendar(calendarA);

        System.out.println("\nРезультати:");
        System.out.println("A: " + calendarA);
        System.out.println("B: " + calendarB);
        System.out.println("Копія A: " + copyOfA);

        System.out.println("\nПорівняння через equals:");
        System.out.println("A.equals(копія A): " + calendarA.equals(copyOfA));
        System.out.println("A.equals(B): " + calendarA.equals(calendarB));

        System.out.println("\nРік " + calendarA.getYear() + " є високосним: "
                + Calendar.isLeapYear(calendarA.getYear()));
        System.out.println("Кількість днів у " + calendarA.getYear() + " році: "
                + Calendar.getDaysInYear(calendarA.getYear()));
        System.out.println("Кількість створених об'єктів Calendar: " + Calendar.getCreatedCount());
    }

    private static Calendar readCalendar(Scanner scanner, String label) {
        while (true) {
            int dayOfYear = readInt(scanner, "Введіть номер дня в році для " + label + ": ");
            int year = readInt(scanner, "Введіть рік для " + label + ": ");
            try {
                return new Calendar(dayOfYear, year);
            } catch (IllegalArgumentException e) {
                System.out.println("Помилка: " + e.getMessage() + ". Спробуйте ще раз.");
            }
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
}

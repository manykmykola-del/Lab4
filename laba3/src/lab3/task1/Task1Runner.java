package lab3.task1;

import java.util.Scanner;

public class Task1Runner {

    public static void run(Scanner scanner) {
        System.out.println("\n--- Завдання 1 (Варіант 8): ієрархія Місце → Область, Місто, Мегаполіс ---");

        int count = readPositiveInt(scanner, "Введіть кількість об'єктів для масиву: ");
        Place[] places = new Place[count];

        for (int i = 0; i < count; i++) {
            System.out.println("\nОберіть тип об'єкта #" + (i + 1) + ":");
            System.out.println("1 - Місце (Place)");
            System.out.println("2 - Область (Region)");
            System.out.println("3 - Місто (City)");
            System.out.println("4 - Мегаполіс (Metropolis)");
            int type = readInt(scanner, "Ваш вибір: ");

            String name = readString(scanner, "Введіть назву: ");
            String country = readString(scanner, "Введіть країну: ");
            int population = readInt(scanner, "Введіть населення: ");
            double area = readDouble(scanner, "Введіть площу (км²): ");

            switch (type) {
                case 2:
                    places[i] = new Region(name, country, population, area,
                            readString(scanner, "Введіть обласний центр: "),
                            readInt(scanner, "Введіть кількість районів: "));
                    break;
                case 3:
                    places[i] = readCity(scanner, name, country, population, area);
                    break;
                case 4:
                    City city = readCity(scanner, name, country, population, area);
                    long agglomeration = readLong(scanner, "Введіть населення агломерації: ");
                    int metroLines = readInt(scanner, "Введіть кількість ліній метро: ");
                    boolean airport = readBoolean(scanner, "Є міжнародний аеропорт? (так/ні): ");
                    places[i] = new Metropolis(city.getName(), city.getCountry(), city.getPopulation(),
                            city.getArea(), city.getRegionName(), city.getStatus(),
                            city.getFoundedYear(), agglomeration, metroLines, airport);
                    break;
                default:
                    places[i] = new Place(name, country, population, area);
                    break;
            }
        }

        System.out.println("\n--- Результати (поліморфний виклик Show()) ---");
        for (int i = 0; i < places.length; i++) {
            System.out.print("[" + (i + 1) + "] ");
            places[i].Show();
        }
    }

    private static City readCity(Scanner scanner, String name, String country,
                                 int population, double area) {
        String regionName = readString(scanner, "Введіть область: ");
        String status = readString(scanner, "Введіть статус міста: ");
        int foundedYear = readInt(scanner, "Введіть рік заснування: ");
        return new City(name, country, population, area, regionName, status, foundedYear);
    }

    private static String readString(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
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

    private static long readLong(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Long.parseLong(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Помилка! Потрібно ввести ціле число.");
            }
        }
    }

    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Помилка! Потрібно ввести число.");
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

    private static boolean readBoolean(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim().toLowerCase();
            if (value.equals("так") || value.equals("т") || value.equals("yes") || value.equals("y")) {
                return true;
            }
            if (value.equals("ні") || value.equals("н") || value.equals("no") || value.equals("n")) {
                return false;
            }
            System.out.println("Введіть \"так\" або \"ні\".");
        }
    }
}

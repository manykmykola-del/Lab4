package lab2;

import java.util.Scanner;

public class Task1GoodsDemo {

    public static void run(Scanner scanner) {
        System.out.println("--- Завдання 1 (Варіант 8): клас Goods ---");

        Goods defaultGoods = new Goods();
        System.out.println("Об'єкт, створений конструктором за замовчуванням:");
        System.out.println(defaultGoods);

        System.out.println("\nВведення першого товару:");
        String nameA = readString(scanner, "Назва товару: ");
        String dateA = readString(scanner, "Дата оформлення (РРРР-ММ-ДД): ");
        double priceA = readDouble(scanner, "Ціна: ");
        int quantityA = readInt(scanner, "Кількість одиниць: ");
        String invoiceA = readString(scanner, "Номер накладної: ");
        Goods goodsA = new Goods(nameA, dateA, priceA, quantityA, invoiceA);

        System.out.println("\nВведення другого товару:");
        String nameB = readString(scanner, "Назва товару: ");
        String dateB = readString(scanner, "Дата оформлення (РРРР-ММ-ДД): ");
        double priceB = readDouble(scanner, "Ціна: ");
        int quantityB = readInt(scanner, "Кількість одиниць: ");
        String invoiceB = readString(scanner, "Номер накладної: ");
        Goods goodsB = new Goods(nameB, dateB, priceB, quantityB, invoiceB);

        Goods copyOfA = new Goods(goodsA);

        System.out.println("\nСтворені об'єкти:");
        System.out.println("A: " + goodsA);
        System.out.println("B: " + goodsB);
        System.out.println("Копія A: " + copyOfA);

        System.out.println("\nПорівняння через equals:");
        System.out.println("A.equals(копія A): " + goodsA.equals(copyOfA));
        System.out.println("A.equals(B): " + goodsA.equals(goodsB));

        double newPrice = readDouble(scanner, "\nВведіть нову ціну для товару A: ");
        int quantityDelta = readInt(scanner, "Введіть зміну кількості для товару A (може бути від'ємною): ");
        goodsA.changePrice(newPrice);
        goodsA.changeQuantity(quantityDelta);

        System.out.println("\nПісля зміни ціни та кількості:");
        System.out.println("A: " + goodsA);
        System.out.println("Копія A (не змінилася): " + copyOfA);

        Goods[] goods = {goodsA, goodsB};
        System.out.printf("\nЗагальна вартість усіх товарів: %.2f грн%n",
                Goods.calculateTotalValue(goods));
        System.out.println("Кількість створених об'єктів Goods: " + Goods.getCreatedCount());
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
}

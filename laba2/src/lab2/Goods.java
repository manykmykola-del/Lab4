package lab2;

import java.util.Objects;

public class Goods {
    private String name;
    private String issueDate;
    private double price;
    private int quantity;
    private String invoiceNumber;

    private static int createdCount;

    {
        name = "Без назви";
        issueDate = "2026-01-01";
        price = 0.0;
        quantity = 0;
        invoiceNumber = "N/A";
    }

    public Goods() {
        createdCount++;
    }

    public Goods(String name, String issueDate, double price, int quantity, String invoiceNumber) {
        this.name = name;
        this.issueDate = issueDate;
        this.price = price;
        this.quantity = quantity;
        this.invoiceNumber = invoiceNumber;
        createdCount++;
    }

    public Goods(Goods other) {
        this(other.name, other.issueDate, other.price, other.quantity, other.invoiceNumber);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(String issueDate) {
        this.issueDate = issueDate;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Ціна не може бути від'ємною");
        }
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Кількість не може бути від'ємною");
        }
        this.quantity = quantity;
    }

    public String getInvoiceNumber() {
        return invoiceNumber;
    }

    public void setInvoiceNumber(String invoiceNumber) {
        this.invoiceNumber = invoiceNumber;
    }

    public void changePrice(double newPrice) {
        setPrice(newPrice);
    }

    public void changeQuantity(int delta) {
        int newQuantity = quantity + delta;
        if (newQuantity < 0) {
            throw new IllegalArgumentException("Після зміни кількість не може бути від'ємною");
        }
        quantity = newQuantity;
    }

    public double calculateValue() {
        return price * quantity;
    }

    public static int getCreatedCount() {
        return createdCount;
    }

    public static double calculateTotalValue(Goods[] goods) {
        double total = 0;
        for (Goods item : goods) {
            if (item != null) {
                total += item.calculateValue();
            }
        }
        return total;
    }

    @Override
    public String toString() {
        return String.format(
                "Товар: %s, дата оформлення: %s, ціна: %.2f грн, кількість: %d, вартість: %.2f грн, накладна: %s",
                name, issueDate, price, quantity, calculateValue(), invoiceNumber);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Goods other = (Goods) obj;
        return Double.compare(other.price, price) == 0
                && quantity == other.quantity
                && Objects.equals(name, other.name)
                && Objects.equals(issueDate, other.issueDate)
                && Objects.equals(invoiceNumber, other.invoiceNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, issueDate, price, quantity, invoiceNumber);
    }
}

package lab2;

import java.util.Objects;

public class Square {
    private double side;

    private static int createdCount;

    {
        side = 1.0;
    }

    public Square() {
        createdCount++;
    }

    public Square(double side) {
        setSide(side);
        createdCount++;
    }

    public Square(Square other) {
        this(other.side);
    }

    public double getSide() {
        return side;
    }

    public void setSide(double side) {
        if (side <= 0) {
            throw new IllegalArgumentException("Сторона квадрата має бути більшою за нуль");
        }
        this.side = side;
    }

    public double calculatePerimeter() {
        return 4 * side;
    }

    public double calculateArea() {
        return side * side;
    }

    public double calculateDiagonal() {
        return side * Math.sqrt(2);
    }

    public static int getCreatedCount() {
        return createdCount;
    }

    public static double calculateTotalArea(Square[] squares) {
        double total = 0;
        for (Square square : squares) {
            if (square != null) {
                total += square.calculateArea();
            }
        }
        return total;
    }

    @Override
    public String toString() {
        return String.format(
                "Квадрат: сторона = %.2f, периметр = %.2f, площа = %.2f, діагональ = %.2f",
                side, calculatePerimeter(), calculateArea(), calculateDiagonal());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Square other = (Square) obj;
        return Double.compare(other.side, side) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(side);
    }
}

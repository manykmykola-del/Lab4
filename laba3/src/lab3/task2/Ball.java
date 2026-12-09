package lab3.task2;

import java.util.Objects;

public class Ball extends Body {
    private double radius;

    public Ball() {
        radius = 1.0;
    }

    public Ball(double radius) {
        setRadius(radius);
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        if (radius <= 0) {
            throw new IllegalArgumentException("Радіус кулі має бути більшим за нуль");
        }
        this.radius = radius;
    }

    @Override
    public double surfaceArea() {
        return 4 * Math.PI * radius * radius;
    }

    @Override
    public double volume() {
        return 4.0 / 3.0 * Math.PI * Math.pow(radius, 3);
    }

    @Override
    public String getName() {
        return "Куля";
    }

    @Override
    public String toString() {
        return String.format("Куля [радіус=%.2f, площа поверхні=%.2f, об'єм=%.2f]",
                radius, surfaceArea(), volume());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Ball other = (Ball) obj;
        return Double.compare(other.radius, radius) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(radius);
    }
}

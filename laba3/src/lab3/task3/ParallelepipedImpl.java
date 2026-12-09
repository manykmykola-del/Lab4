package lab3.task3;

import java.util.Objects;

public class ParallelepipedImpl implements BodyInterface {
    private double a;
    private double b;
    private double c;

    public ParallelepipedImpl() {
        a = 1.0;
        b = 1.0;
        c = 1.0;
    }

    public ParallelepipedImpl(double a, double b, double c) {
        setA(a);
        setB(b);
        setC(c);
    }

    public double getA() {
        return a;
    }

    public void setA(double a) {
        validate(a);
        this.a = a;
    }

    public double getB() {
        return b;
    }

    public void setB(double b) {
        validate(b);
        this.b = b;
    }

    public double getC() {
        return c;
    }

    public void setC(double c) {
        validate(c);
        this.c = c;
    }

    private void validate(double value) {
        if (value <= 0) {
            throw new IllegalArgumentException("Вимір паралелепіпеда має бути більшим за нуль");
        }
    }

    @Override
    public double surfaceArea() {
        return 2 * (a * b + a * c + b * c);
    }

    @Override
    public double volume() {
        return a * b * c;
    }

    @Override
    public String getName() {
        return "Паралелепіпед";
    }

    @Override
    public String toString() {
        return String.format("ParallelepipedImpl [a=%.2f, b=%.2f, c=%.2f, площа поверхні=%.2f, об'єм=%.2f]",
                a, b, c, surfaceArea(), volume());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ParallelepipedImpl other = (ParallelepipedImpl) obj;
        return Double.compare(other.a, a) == 0
                && Double.compare(other.b, b) == 0
                && Double.compare(other.c, c) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(a, b, c);
    }
}

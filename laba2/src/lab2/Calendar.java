package lab2;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.Objects;

public class Calendar {
    private int year;
    private int dayOfYear;

    private static int createdCount;

    private static final String[] MONTH_NAMES = {
            "", "січня", "лютого", "березня", "квітня", "травня", "червня",
            "липня", "серпня", "вересня", "жовтня", "листопада", "грудня"
    };

    {
        year = LocalDate.now().getYear();
        dayOfYear = 1;
    }

    public Calendar() {
        createdCount++;
    }

    public Calendar(int dayOfYear, int year) {
        validate(dayOfYear, year);
        this.dayOfYear = dayOfYear;
        this.year = year;
        createdCount++;
    }

    public Calendar(String value) {
        this(parseDay(value), parseYear(value));
    }

    public Calendar(Calendar other) {
        this(other.dayOfYear, other.year);
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        validate(dayOfYear, year);
        this.year = year;
    }

    public int getDayOfYear() {
        return dayOfYear;
    }

    public void setDayOfYear(int dayOfYear) {
        validate(dayOfYear, year);
        this.dayOfYear = dayOfYear;
    }

    public LocalDate resolveDate() {
        return LocalDate.ofYearDay(year, dayOfYear);
    }

    public int getDayOfMonth() {
        return resolveDate().getDayOfMonth();
    }

    public int getMonthNumber() {
        return resolveDate().getMonthValue();
    }

    public String getMonthName() {
        return MONTH_NAMES[getMonthNumber()];
    }

    public String getWeekdayName() {
        DayOfWeek day = resolveDate().getDayOfWeek();
        switch (day) {
            case MONDAY:
                return "понеділок";
            case TUESDAY:
                return "вівторок";
            case WEDNESDAY:
                return "середа";
            case THURSDAY:
                return "четвер";
            case FRIDAY:
                return "п'ятниця";
            case SATURDAY:
                return "субота";
            default:
                return "неділя";
        }
    }

    public static boolean isLeapYear(int year) {
        return LocalDate.of(year, 1, 1).lengthOfYear() == 366;
    }

    public static int getDaysInYear(int year) {
        return LocalDate.of(year, 1, 1).lengthOfYear();
    }

    public static int getCreatedCount() {
        return createdCount;
    }

    private static void validate(int dayOfYear, int year) {
        if (year < 1) {
            throw new IllegalArgumentException("Рік має бути додатним");
        }
        int days = getDaysInYear(year);
        if (dayOfYear < 1 || dayOfYear > days) {
            throw new IllegalArgumentException(
                    "Номер дня має бути в діапазоні 1.." + days + " для " + year + " року");
        }
    }

    private static int parseDay(String value) {
        String[] parts = value.trim().split("\\.");
        if (parts.length != 2) {
            throw new IllegalArgumentException("Очікується формат \"день.рік\"");
        }
        return Integer.parseInt(parts[0]);
    }

    private static int parseYear(String value) {
        String[] parts = value.trim().split("\\.");
        if (parts.length != 2) {
            throw new IllegalArgumentException("Очікується формат \"день.рік\"");
        }
        return Integer.parseInt(parts[1]);
    }

    @Override
    public String toString() {
        return String.format("%d-й день %d року: %d %s, %s",
                dayOfYear, year, getDayOfMonth(), getMonthName(), getWeekdayName());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Calendar other = (Calendar) obj;
        return year == other.year && dayOfYear == other.dayOfYear;
    }

    @Override
    public int hashCode() {
        return Objects.hash(year, dayOfYear);
    }
}

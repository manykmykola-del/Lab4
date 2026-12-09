package lab3.task1;

public class Place {
    private String name;
    private String country;
    private int population;
    private double area;

    public Place() {
    }

    public Place(String name, String country, int population, double area) {
        this.name = name;
        this.country = country;
        this.population = population;
        this.area = area;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public int getPopulation() {
        return population;
    }

    public void setPopulation(int population) {
        this.population = population;
    }

    public double getArea() {
        return area;
    }

    public void setArea(double area) {
        this.area = area;
    }

    public void Show() {
        System.out.println("Місце: " + name + ", країна: " + country
                + ", населення: " + population + ", площа: " + area + " км²");
    }
}

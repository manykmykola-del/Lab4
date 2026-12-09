package lab3.task1;

public class City extends Place {
    private String regionName;
    private String status;
    private int foundedYear;

    public City() {
    }

    public City(String name, String country, int population, double area,
                String regionName, String status, int foundedYear) {
        super(name, country, population, area);
        this.regionName = regionName;
        this.status = status;
        this.foundedYear = foundedYear;
    }

    public String getRegionName() {
        return regionName;
    }

    public void setRegionName(String regionName) {
        this.regionName = regionName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getFoundedYear() {
        return foundedYear;
    }

    public void setFoundedYear(int foundedYear) {
        this.foundedYear = foundedYear;
    }

    @Override
    public void Show() {
        System.out.println("Місто: " + getName() + ", країна: " + getCountry()
                + ", населення: " + getPopulation() + ", площа: " + getArea() + " км²"
                + ", область: " + regionName + ", статус: " + status
                + ", рік заснування: " + foundedYear);
    }
}

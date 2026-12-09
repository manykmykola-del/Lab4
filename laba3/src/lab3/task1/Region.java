package lab3.task1;

public class Region extends Place {
    private String administrativeCenter;
    private int districtsCount;

    public Region() {
    }

    public Region(String name, String country, int population, double area,
                  String administrativeCenter, int districtsCount) {
        super(name, country, population, area);
        this.administrativeCenter = administrativeCenter;
        this.districtsCount = districtsCount;
    }

    public String getAdministrativeCenter() {
        return administrativeCenter;
    }

    public void setAdministrativeCenter(String administrativeCenter) {
        this.administrativeCenter = administrativeCenter;
    }

    public int getDistrictsCount() {
        return districtsCount;
    }

    public void setDistrictsCount(int districtsCount) {
        this.districtsCount = districtsCount;
    }

    @Override
    public void Show() {
        System.out.println("Область: " + getName() + ", країна: " + getCountry()
                + ", населення: " + getPopulation() + ", площа: " + getArea() + " км²"
                + ", обласний центр: " + administrativeCenter
                + ", кількість районів: " + districtsCount);
    }
}

package lab3.task1;

public class Metropolis extends City {
    private long agglomerationPopulation;
    private int metroLines;
    private boolean internationalAirport;

    public Metropolis() {
    }

    public Metropolis(String name, String country, int population, double area,
                      String regionName, String status, int foundedYear,
                      long agglomerationPopulation, int metroLines, boolean internationalAirport) {
        super(name, country, population, area, regionName, status, foundedYear);
        this.agglomerationPopulation = agglomerationPopulation;
        this.metroLines = metroLines;
        this.internationalAirport = internationalAirport;
    }

    public long getAgglomerationPopulation() {
        return agglomerationPopulation;
    }

    public void setAgglomerationPopulation(long agglomerationPopulation) {
        this.agglomerationPopulation = agglomerationPopulation;
    }

    public int getMetroLines() {
        return metroLines;
    }

    public void setMetroLines(int metroLines) {
        this.metroLines = metroLines;
    }

    public boolean isInternationalAirport() {
        return internationalAirport;
    }

    public void setInternationalAirport(boolean internationalAirport) {
        this.internationalAirport = internationalAirport;
    }

    @Override
    public void Show() {
        System.out.println("Мегаполіс: " + getName() + ", країна: " + getCountry()
                + ", населення: " + getPopulation() + ", площа: " + getArea() + " км²"
                + ", область: " + getRegionName() + ", статус: " + getStatus()
                + ", рік заснування: " + getFoundedYear()
                + ", населення агломерації: " + agglomerationPopulation
                + ", ліній метро: " + metroLines
                + ", міжнародний аеропорт: " + (internationalAirport ? "так" : "ні"));
    }
}

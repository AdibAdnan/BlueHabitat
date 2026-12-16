package aquarium;

public class Reptiles extends Animal {
    private static int countReptile = 0;
    private double baskingTemperature;
    private double maxTimeUnderwater;
    private boolean requiresDryLand;

    public Reptiles(String speciesName, String scientificName, double weight, String dietType,
                    double minTemp, double maxTemp, double minPh, double maxPh, double dailyFood,
                    double baskingTemperature, double maxTimeUnderwater, boolean requiresDryLand) {
        super(speciesName, scientificName, weight, dietType, minTemp, maxTemp, minPh, maxPh, dailyFood);
        countReptile++;
        this.baskingTemperature = baskingTemperature;
        this.maxTimeUnderwater = maxTimeUnderwater;
        this.requiresDryLand = requiresDryLand;
    }

    public static int getCountReptile() {
        return countReptile;
    }

    public double getBaskingTemperature() {
        return baskingTemperature;
    }

    public double getMaxTimeUnderwater() {
        return maxTimeUnderwater;
    }

    public boolean isRequiresDryLand() {
        return requiresDryLand;
    }

    @Override
    public double calculateDailyFood() {
        return getWeight() * 0.015;
    }

    @Override
    public String getSpeciesType() {
        return "Reptile";
    }

    public void regulateTemperature(double currentTankTemp) {
        if (currentTankTemp < baskingTemperature) {
            System.out.println(getSpeciesName() + " high temp.");
        } else {
            System.out.println(getSpeciesName() + " temp is good.");
        }
    }

    @Override
    public String toString() {
        return "Reptiles [" + super.toString() + ", baskingTemperature=" + baskingTemperature
                + ", maxTimeUnderwater=" + maxTimeUnderwater + ", requiresDryLand=" + requiresDryLand + "]";
    }
}
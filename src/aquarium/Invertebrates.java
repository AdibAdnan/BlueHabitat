package aquarium;

public class Invertebrates extends Animal {
    private static int countInvertebrate = 0;
    private boolean isMolting;
    private double calciumRequirement;

    public Invertebrates(String speciesName, String scientificName, double weight, String dietType,
                         double minTemp, double maxTemp, double minPh, double maxPh, double dailyFood,
                         boolean isMolting, double calciumRequirement) {
        super(speciesName, scientificName, weight, dietType, minTemp, maxTemp, minPh, maxPh, dailyFood);
        countInvertebrate++;
        this.isMolting = isMolting;
        this.calciumRequirement = calciumRequirement;
    }

    public static int getCountInvertebrate() {
        return countInvertebrate;
    }

    public boolean isMolting() {
        return isMolting;
    }

    public double getCalciumRequirement() {
        return calciumRequirement;
    }

    @Override
    public double calculateDailyFood() {
        return getWeight() * 0.01;
    }

    @Override
    public String getSpeciesType() {
        return "Invertebrate";
    }


    public void checkMoltingStatus() {
        if (isMolting) {
            System.out.println(getSpeciesName() + " It is molting; it should not be disturbed!");
        } else {
            System.out.println(getSpeciesName() + " normal durumday.");
        }
    }

    @Override
    public String toString() {
        return "Invertebrates [" + super.toString() + ", isMolting=" + isMolting
                + ", calciumRequirement=" + calciumRequirement + "]";
    }
}

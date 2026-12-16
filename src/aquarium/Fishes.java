package aquarium;

public class Fishes extends Animal {
    private static int countFish = 0;
    private String waterSalinity; 

    public Fishes(String speciesName, String scientificName, double weight, String dietType,
                  double minTemp, double maxTemp, double minPh, double maxPh, double dailyFood, String waterSalinity) {
        super(speciesName, scientificName, weight, dietType, minTemp, maxTemp, minPh, maxPh, dailyFood);
        countFish++;
        this.waterSalinity = waterSalinity;
    }

    public static int getCountFish() {
        return countFish;
    }

    public String getWaterSalinity() {
        return waterSalinity;
    }

    @Override
    public boolean isSaltWater() {
        if (waterSalinity == null) {
            return super.isSaltWater();
        }
        // what value will be here?
        return waterSalinity.equalsIgnoreCase("saltwater");
    }

    @Override
    public double calculateDailyFood() {
        return getWeight() * 0.02; 
    }

    @Override
    public String getSpeciesType() {
        return "Fish";
    }

   
    public void swimSpeedCheck(double currentWaterFlow) {
        System.out.println(getSpeciesName() + " water flow speed " + currentWaterFlow);
    }

    @Override
    public String toString() {
        return "Fishes [" + super.toString() + ", waterSalinity=" + waterSalinity + "]";
    }
}
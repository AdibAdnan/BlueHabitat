package aquarium;

public abstract class Animal {
    private String id;
    private String speciesName;
    private String scientificName;
    private double weight;
    private String dietType;
    private double minTemperature;
    private double maxTemperature;
    private double minPhLevel;
    private double maxPhLevel;
    private double dailyFoodRequirement;
    private boolean saltWater;
    private String tankId;
    
    private static int totalSpecies = 0;
    private static int nextId = 1;
    private static final String PREFIX = "S-";

    public Animal(String speciesName, String scientificName, double weight, String dietType,
                   double minTemperature, double maxTemperature, double minPhLevel, double maxPhLevel, double dailyFoodRequirement) {
        this.id = PREFIX + nextId++;
        totalSpecies++;
        this.speciesName = speciesName;
        this.scientificName = scientificName;
        this.weight = weight;
        this.dietType = dietType;
        this.minTemperature = minTemperature;
        this.maxTemperature = maxTemperature;
        this.minPhLevel = minPhLevel;
        this.maxPhLevel = maxPhLevel;
        this.dailyFoodRequirement = dailyFoodRequirement;
        this.saltWater = false;
        this.tankId = "";
    }

    public abstract double calculateDailyFood();

    public abstract String getSpeciesType();

    @Override
    public String toString() {
        return "id=" + id + ", speciesName=" + speciesName + ", scientificName=" + scientificName
                + ", weight=" + weight + ", dietType=" + dietType + ", minTemperature=" + minTemperature
                + ", maxTemperature=" + maxTemperature + ", minPhLevel=" + minPhLevel + ", maxPhLevel="
                + maxPhLevel + ", dailyFoodRequirement=" + dailyFoodRequirement + ", saltWater=" + saltWater;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Animal species = (Animal) o;
        return id.equals(species.id);
    }
    
    public static int getTotalSpecies() {
        return totalSpecies;
    }

    public String getId() {
        return id;
    }

    // Overrides the temporary ID with the real database ID (PREFIX + dbId) and keeps nextId ahead of it
    public void setDbId(int dbId) {
        this.id = PREFIX + dbId;
        if (dbId >= nextId) {
            nextId = dbId + 1;
        }
    }

    public String getSpeciesName() {
        return speciesName;
    }

    public String getScientificName() {
        return scientificName;
    }

    public double getWeight() {
        return weight;
    }

    public String getDietType() {
        return dietType;
    }

    public double getMinTemperature() {
        return minTemperature;
    }

    public double getMaxTemperature() {
        return maxTemperature;
    }

    public double getMinPhLevel() {
        return minPhLevel;
    }

    public double getMaxPhLevel() {
        return maxPhLevel;
    }

    public double getDailyFoodRequirement() {
        return dailyFoodRequirement;
    }

    // We might delete this method. But is here to add animals to tanks
    public boolean isSaltWater() {
        return saltWater;
    }

    public void setSaltWater(boolean saltWater) {
        this.saltWater = saltWater;
    }

    public String getTankId() {
        return tankId;
    }

    public void setTankId(String tankId) {
        this.tankId = tankId;
    }
}

package animal_classes;

public abstract class Animal {
    private int id;
    private String speciesName;
    private String scientificName;
    private double weight;
    private String dietType;
    private double minTemperature;
    private double maxTemperature;
    private double minPhLevel;
    private double maxPhLevel;
    private int tankId;
    protected double dailyFoodRequirement;
    
    private static int totalSpecies = 0;
//    private static int nextId = 1;
//    private static final String PREFIX = "S-";

    public Animal(int id, String speciesName, String scientificName, double weight, String dietType,
                   double minTemperature, double maxTemperature, double minPhLevel, double maxPhLevel, int tankId) {
        this.id = id;
        this.speciesName = speciesName;
        this.scientificName = scientificName;
        this.weight = weight;
        this.dietType = dietType;
        this.minTemperature = minTemperature;
        this.maxTemperature = maxTemperature;
        this.minPhLevel = minPhLevel;
        this.maxPhLevel = maxPhLevel;
        this.tankId = tankId;
    }

    public void calculateDailyFood() {
        this.dailyFoodRequirement =  0.0;
    };

    @Override
    public String toString() {
        return "Species [ID=" + id + ", Name=" + speciesName + ", Scientific Name=" + scientificName + "]";
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Animal species = (Animal) o;
        return id == species.id;
    }
    
//  abstract class
    public abstract String getSpeciesType();
    
//    getters and setters
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getSpeciesName() {
		return speciesName;
	}

	public void setSpeciesName(String speciesName) {
		this.speciesName = speciesName;
	}

	public String getScientificName() {
		return scientificName;
	}

	public void setScientificName(String scientificName) {
		this.scientificName = scientificName;
	}

	public double getWeight() {
		return weight;
	}

	public void setWeight(double weight) {
		this.weight = weight;
	}

	public String getDietType() {
		return dietType;
	}

	public void setDietType(String dietType) {
		this.dietType = dietType;
	}

	public double getMinTemperature() {
		return minTemperature;
	}

	public void setMinTemperature(double minTemperature) {
		this.minTemperature = minTemperature;
	}

	public double getMaxTemperature() {
		return maxTemperature;
	}

	public void setMaxTemperature(double maxTemperature) {
		this.maxTemperature = maxTemperature;
	}

	public double getMinPhLevel() {
		return minPhLevel;
	}

	public void setMinPhLevel(double minPhLevel) {
		this.minPhLevel = minPhLevel;
	}

	public double getMaxPhLevel() {
		return maxPhLevel;
	}

	public void setMaxPhLevel(double maxPhLevel) {
		this.maxPhLevel = maxPhLevel;
	}

	public int getTankId() {
		return tankId;
	}

	public void setTankId(int tankId) {
		this.tankId = tankId;
	}
    
}

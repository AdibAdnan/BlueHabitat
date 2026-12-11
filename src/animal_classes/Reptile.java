package animal_classes;

public class Reptile extends Animal{
    private double baskingTemperature;
    private double maxTimeUnderwater;
    private boolean requiresDryLand;

    public Reptile(int id,String speciesName, String scientificName, double weight, String dietType,
                    double minTemp, double maxTemp, double minPh, double maxPh,
                    double baskingTemperature, double maxTimeUnderwater, boolean requiresDryLand, int tankId) {
        super(id,speciesName, scientificName, weight, dietType, minTemp, maxTemp, minPh, maxPh, tankId);
        this.baskingTemperature = baskingTemperature;
        this.maxTimeUnderwater = maxTimeUnderwater;
        this.requiresDryLand = requiresDryLand;
    }

    @Override
    public void calculateDailyFood() {
        this.dailyFoodRequirement =  getWeight() * 0.015;
    }

    public void regulateTemperature(double currentTankTemp) {
        if (currentTankTemp < baskingTemperature) {
            System.out.println(getSpeciesName() + " high temp.");
        } else {
            System.out.println(getSpeciesName() + " temp is good.");
        }
    }
    
    public String getSpeciesType() {
    	return "Reptile";
    }
    
	public double getBaskingTemperature() {
		return baskingTemperature;
	}

	public void setBaskingTemperature(double baskingTemperature) {
		this.baskingTemperature = baskingTemperature;
	}

	public double getMaxTimeUnderwater() {
		return maxTimeUnderwater;
	}

	public void setMaxTimeUnderwater(double maxTimeUnderwater) {
		this.maxTimeUnderwater = maxTimeUnderwater;
	}

	public boolean isRequiresDryLand() {
		return requiresDryLand;
	}

	public void setRequiresDryLand(boolean requiresDryLand) {
		this.requiresDryLand = requiresDryLand;
	}
}

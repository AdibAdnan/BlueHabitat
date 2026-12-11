package animal_classes;

public class Fish extends Animal{
    private String waterSalinity; 

    public Fish(int id, String speciesName, String scientificName, double weight, String dietType,
                  double minTemp, double maxTemp, double minPh, double maxPh, String waterSalinity, int tankId) {
        super(id,speciesName, scientificName, weight, dietType, minTemp, maxTemp, minPh, maxPh, tankId);
        this.waterSalinity = waterSalinity;
    }

    @Override
    public void  calculateDailyFood() {
         this.dailyFoodRequirement =  getWeight() * 0.02; 
    }

   
    public void swimSpeedCheck(double currentWaterFlow) {
        System.out.println(getSpeciesName() + " water flow speed " + currentWaterFlow);
    }
    public String getSpeciesType() {
    	return "Fish";
    }
    
    
    // getters and setters
	public String getWaterSalinity() {
		return waterSalinity;
	}

	public void setWaterSalinity(String waterSalinity) {
		this.waterSalinity = waterSalinity;
	}
    
}

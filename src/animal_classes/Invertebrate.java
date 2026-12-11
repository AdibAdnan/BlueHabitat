package animal_classes;

public class Invertebrate extends Animal{
    private boolean isMolting;

    public Invertebrate(int id,String speciesName, String scientificName, double weight, String dietType,
                         double minTemp, double maxTemp, double minPh, double maxPh,
                         boolean isMolting, int tankId) {
        super(id, speciesName, scientificName, weight, dietType, minTemp, maxTemp, minPh, maxPh, tankId);
        this.isMolting = isMolting;
    }

    @Override
    public void calculateDailyFood() {
        this.dailyFoodRequirement =  getWeight() * 0.01;
    }


    public void checkMoltingStatus() {
        if (isMolting) {
            System.out.println(getSpeciesName() + " It is molting; it should not be disturbed!");
        } else {
            System.out.println(getSpeciesName() + " normal durumday.");
        }
    }
    
    public String getSpeciesType() {
    	return "Invertebrate";
    }

	public boolean isMolting() {
		return isMolting;
	}

	public void setMolting(boolean isMolting) {
		this.isMolting = isMolting;
	}
    
    
}

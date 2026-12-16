package aquarium;

import java.util.ArrayList;

/* This is the class for tanks. It will hold properties of each tank */
public class Tank {
	private static int nextId = 1;
	private static final String PREFIX = "T-";

	private String id;
	private final int capacity;
	private final boolean saltWater;

	private double temperature;
	private double phLevel;
	private double oxygenLevel;
	private double pollutionLevel;
	private double foodReserve;

	private final TankPopulation population;

	public Tank(int capacity, boolean saltWater) {
		this.id = PREFIX + nextId++;
		this.capacity = capacity;
		this.saltWater = saltWater;
		this.temperature = 0.0;
		this.phLevel = 0.0;
		this.oxygenLevel = 0.0;
		this.pollutionLevel = 0.0;
		this.foodReserve = 0.0;
		this.population = new TankPopulation(capacity);
	}

	public String getId() {
		return id;
	}

	/* Note: Animal, Tank and Person all implement getId() and setDbId(int).
	   This can later be extracted into a shared interface (e.g., Identifiable) for polymorphism. */
	// Overrides the temporary ID with the real database ID (PREFIX + dbId) and keeps nextId ahead of it
	public void setDbId(int dbId) {
		this.id = PREFIX + dbId;
		if (dbId >= nextId) {
			nextId = dbId + 1;
		}
	}

	public int getCapacity() {
		return capacity;
	}

	public boolean isSaltWater() {
		return saltWater;
	}

	public double getTemperature() {
		return temperature;
	}

	public double getPhLevel() {
		return phLevel;
	}

	public double getOxygenLevel() {
		return oxygenLevel;
	}

	public double getPollutionLevel() {
		return pollutionLevel;
	}

	public double getFoodReserve() {
		return foodReserve;
	}

	public void setTemperature(double temperature) {
		if (temperature >= 0) {
			this.temperature = temperature;
		}
	}

	public void setPhLevel(double phLevel) {
		if (phLevel >= 0 && phLevel <= 14) {
			this.phLevel = phLevel;
		}
	}

	public void setOxygenLevel(double oxygenLevel) {
		if (oxygenLevel >= 0) {
			this.oxygenLevel = oxygenLevel;
		}
	}

	public void setPollutionLevel(double pollutionLevel) {
		if (pollutionLevel >= 0) {
			this.pollutionLevel = pollutionLevel;
		}
	}

	public boolean canAddAnimal(Animal a) {
		// TODO: Restore capacity and saltWater compatibility check once tanks table is ready
		return true;
	}

	public boolean addAnimal(Animal a) {
		if (!canAddAnimal(a)) {
			return false;
		}
		return population.addAnimal(a);
	}

	/* 	These functions are written like this beacuse we want to
	   	seperate specific methods related to animals within tank
		and not implement them here. 
		
		This class will only manage properties related to a tank
	*/
	public Animal removeAnimal(String animalId) {
		return population.removeAnimal(animalId);
	}

	public Animal searchAnimal(String animalId) {
		return population.searchAnimal(animalId);
	}

	public boolean updateAnimal(Animal a) {
		// TODO: Update existing animal in tank population
		return false;
	}

	public ArrayList<Animal> getAnimalList() {
		return population.getAnimalList();
	}

	public boolean isFull() {
		return population.isFull();
	}

	public boolean isEmpty() {
		return population.isEmpty();
	}

	public int countOfAnimal() {
		return population.countOfAnimal();
	}

	public double calculateTotalDailyFood() {
		return population.calculateTotalDailyFood();
	}

	public String displayAnimals() {
		return population.displayAnimals();
	}

	public boolean addFood(double amount) {
		if (amount <= 0) {
			return false;
		}
		foodReserve += amount;
		return true;
	}

	public boolean hasEnoughFood() {
		return foodReserve >= calculateTotalDailyFood();
	}

	public boolean feedAnimals() {
		if (!hasEnoughFood()) {
			return false;
		}
		foodReserve -= calculateTotalDailyFood();
		return true;
	}

	@Override
	public String toString() {
		return "Tank [id=" + id + ", capacity=" + capacity + ", saltWater=" + saltWater
				+ ", temperature=" + temperature + ", phLevel=" + phLevel + ", oxygenLevel=" + oxygenLevel
				+ ", pollutionLevel=" + pollutionLevel + ", foodReserve=" + foodReserve
				+ ", animalCount=" + countOfAnimal() + "]";
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		Tank other = (Tank) o;
		return id.equals(other.id);
	}
}

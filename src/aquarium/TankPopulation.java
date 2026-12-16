package aquarium;

import java.util.ArrayList;

/* This class is resposible for managing animals in a tank.
	It is created to abstract   */
public class TankPopulation {
	private final ArrayList<Animal> animals;
	private final int capacity;

	public TankPopulation(int capacity) {
		this.capacity = capacity;
		this.animals = new ArrayList<>();
	}

	public boolean addAnimal(Animal a) {
		if (a == null || isFull() || searchAnimal(a.getId()) != null) {
			return false;
		}
		animals.add(a);
		return true;
	}

	public Animal removeAnimal(String id) {
		Animal animal = searchAnimal(id);
		if (animal == null) {
			return null;
		}
		animals.remove(animal);
		return animal;
	}

	public Animal searchAnimal(String id) {
		if (id == null) {
			return null;
		}
		for (Animal a : animals) {
			if (a.getId().equals(id)) {
				return a;
			}
		}
		return null;
	}

	public ArrayList<Animal> getAnimalList() {
		return animals;
	}

	public boolean isFull() {
		return animals.size() >= capacity;
	}

	public boolean isEmpty() {
		return animals.isEmpty();
	}

	public int countOfAnimal() {
		return animals.size();
	}

	public double calculateTotalDailyFood() {
		double total = 0.0;
		for (Animal a : animals) {
			total += a.calculateDailyFood();
		}
		return total;
	}

	public String displayAnimals() {
		if (animals.isEmpty()) {
			return "No animals in this tank.";
		}
		StringBuilder sb = new StringBuilder();
		for (Animal a : animals) {
			sb.append(a.toString()).append("\n");
		}
		return sb.toString();
	}
}

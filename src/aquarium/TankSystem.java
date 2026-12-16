package aquarium;

import java.util.ArrayList;

/* This is the system class for managing tank objects. 
   It will be responsible for adding, deleting tanks 
*/
public class TankSystem {
	private ArrayList<Tank> tanks = new ArrayList<>();

	public void setTankList(ArrayList<Tank> tankList) {
		this.tanks = tankList;
	}

	public ArrayList<Tank> getTankList() {
		return tanks;
	}

	public ArrayList<Animal> getAnimalList() {
		ArrayList<Animal> allAnimals = new ArrayList<>();
		for (Tank tank : tanks) {
			for (Animal a : tank.getAnimalList()) {
				allAnimals.add(a);
			}
		}
		return allAnimals;
	}

	public boolean updateAnimal(Animal a, String tankId) {
		// TODO: Update animal in its tank (and move tank if tankId changed)
		return false;
	}

	public boolean addTank(Tank t) {
		if (t == null || searchTank(t.getId()) != null) {
			return false;
		}
		tanks.add(t);
		return true;
	}

	public boolean removeTank(String id) {
		Tank tank = searchTank(id);
		if (tank == null || !tank.isEmpty()) {
			return false;
		}
		tanks.remove(tank);
		return true;
	}

	public Tank searchTank(String id) {
		if (id == null) {
			return null;
		}
		for (Tank tank : tanks) {
			if (tank.getId().equals(id)) {
				return tank;
			}
		}
		return null;
	}

	public String displayTanks() {
		if (tanks.isEmpty()) {
			return "No tanks exist.";
		}
		StringBuilder sb = new StringBuilder();
		for (Tank tank : tanks) {
			sb.append(tank.toString()).append("\n");
		}
		return sb.toString();
	}

	public boolean addAnimal(Animal a, String tankId) {
		if (a == null || tankId == null) {
			return false;
		}
		// If animal already in another tank
		if (findTankOf(a.getId()) != null) {
			return false;
		}
		Tank tank = searchTank(tankId);
		if (tank == null) {
			return false;
		}
		return tank.addAnimal(a);
	}

	public Tank findTankOf(String animalId) {
		if (animalId == null) {
			return null;
		}
		for (Tank tank : tanks) {
			if (tank.searchAnimal(animalId) != null) {
				return tank;
			}
		}
		return null;
	}

	public Animal searchAnimal(String animalId) {
		Tank tank = findTankOf(animalId);
		if (tank == null) {
			return null;
		}
		return tank.searchAnimal(animalId);
	}

	public Animal removeAnimal(String animalId) {
		Tank tank = findTankOf(animalId);
		if (tank == null) {
			return null;
		}
		return tank.removeAnimal(animalId);
	}

	public boolean moveAnimal(String animalId, String targetTankId) {
		if (animalId == null || targetTankId == null) {
			return false;
		}
		Tank source = findTankOf(animalId);
		Tank target = searchTank(targetTankId);
		if (source == null || target == null || source.equals(target)) {
			return false;
		}
		Animal animal = source.searchAnimal(animalId);
		if (!target.canAddAnimal(animal)) {
			return false;
		}
		source.removeAnimal(animalId);
		return target.addAnimal(animal);
	}

	public String displayAllAnimals() {
		if (tanks.isEmpty()) {
			return "No tanks exist.";
		}
		StringBuilder sb = new StringBuilder();
		for (Tank tank : tanks) {
			sb.append("Tank ").append(tank.getId()).append(":\n");
			sb.append(tank.displayAnimals()).append("\n");
		}
		return sb.toString();
	}

	public double calculateTotalDailyFood() {
		double total = 0.0;
		for (Tank tank : tanks) {
			total += tank.calculateTotalDailyFood();
		}
		return total;
	}
}

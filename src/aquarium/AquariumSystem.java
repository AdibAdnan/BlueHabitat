package aquarium;

import java.util.ArrayList;

/* 	This is main system class that will manage whole business logic
	and provide methods to access other classes below it. With this way 
	we can seperate concerns of managing objects in this class.

	GUI will also only use this class.  
 */
public class AquariumSystem {
	private static TankSystem tankSystem = new TankSystem();
	private static EmployeeSystem employeeSystem = new EmployeeSystem();
	private static CustomerSystem customerSystem = new CustomerSystem();
	private static Person currentUser = null;

	public static void loadAllData() {
		ArrayList<Tank> tanks = DatabaseConnector.loadTanks();
		tankSystem.setTankList(tanks);

		ArrayList<Animal> animals = DatabaseConnector.loadAnimals();
		for (Animal a : animals) {
			tankSystem.addAnimal(a, a.getTankId());
		}

		ArrayList<Person> users = DatabaseConnector.loadUsers();
		ArrayList<Employee> employees = new ArrayList<>();
		ArrayList<Customer> customers = new ArrayList<>();
		for (Person p : users) {
			if (p instanceof Employee) {
				employees.add((Employee) p);
			} else if (p instanceof Customer) {
				customers.add((Customer) p);
			}
		}
		employeeSystem.setEmployeeList(employees);
		customerSystem.setCustomerList(customers);
	}

	public static Person getCurrentUser() {
		return currentUser;
	}

	public static Person login(String email, String password, String loginAs) {
		Person user = DatabaseConnector.findUser(loginAs, email, password);
		if (user != null) {
			currentUser = user;
		}
		return user;
	}

	public static void logout() {
		currentUser = null;
	}

	public static boolean addTank(Tank t) {
		// TODO: Connect to DB via DatabaseConnector before adding to RAM
		return tankSystem.addTank(t);
	}

	public static ArrayList<Animal> getAnimalList() {
		return tankSystem.getAnimalList();
	}

	public static boolean addAnimal(Animal a, String tankId) {
		// TODO: Complete DB insert in DatabaseConnector.insertAnimal
		if (!DatabaseConnector.insertAnimal(a, tankId)) {
			return false;
		}
		a.setTankId(tankId);
		return tankSystem.addAnimal(a, tankId);
	}

	public static boolean updateAnimal(Animal a, String tankId) {
		// TODO: Complete DB update in DatabaseConnector.updateAnimal
		if (!DatabaseConnector.updateAnimal(a, tankId)) {
			return false;
		}
		a.setTankId(tankId);
		return tankSystem.updateAnimal(a, tankId);
	}

	public static boolean removeAnimal(String animalId) {
		// TODO: Complete DB delete in DatabaseConnector.deleteAnimal
		if (!DatabaseConnector.deleteAnimal(animalId)) {
			return false;
		}
		return tankSystem.removeAnimal(animalId) != null;
	}

	public static Animal searchAnimal(String animalId) {
		return tankSystem.searchAnimal(animalId);
	}

	public static String displayAllAnimals() {
		return tankSystem.displayAllAnimals();
	}

	public static boolean registerCustomer(Customer c) {
		// TODO: Connect to DB via DatabaseConnector before adding to RAM
		return customerSystem.addCustomer(c);
	}

	public static boolean addEmployee(Employee e) {
		// TODO: Connect to DB via DatabaseConnector before adding to RAM
		return employeeSystem.addEmployee(e);
	}

	public static int getEmployeeCount() {
		return Employee.getCountEmployee();
	}

	public static int getCustomerCount() {
		return Customer.getCountCustomer();
	}

	public static int getAnimalCountByType(String speciesType) {
		if (speciesType.equalsIgnoreCase("Fish")) {
			return Fishes.getCountFish();
		} else if (speciesType.equalsIgnoreCase("Reptile")) {
			return Reptiles.getCountReptile();
		} else if (speciesType.equalsIgnoreCase("Invertebrate")) {
			return Invertebrates.getCountInvertebrate();
		}
		return 0;
	}

	public static double calculateTotalDailyFood() {
		return tankSystem.calculateTotalDailyFood();
	}
}

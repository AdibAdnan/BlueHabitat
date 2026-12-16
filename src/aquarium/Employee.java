package aquarium;

public class Employee extends Person {
	private static int countEmployee = 0;

	private double salary;
	private String hireDate;
	private boolean canAddEmployee;
	private boolean canRemoveEmployee;
	private boolean canAddAnimal;
	private boolean canRemoveAnimal;
	private boolean canRemoveTank;

	public Employee(String name, String email, String password, String hireDate, double salary) {
		super(name, email, password);
		countEmployee++;
		this.hireDate = hireDate;
		if (salary >= 0) {
			this.salary = salary;
		}
		this.canAddEmployee = false;
		this.canRemoveEmployee = false;
		this.canAddAnimal = false;
		this.canRemoveAnimal = false;
		this.canRemoveTank = false;
	}

	public static int getCountEmployee() {
		return countEmployee;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double s) {
		if (s >= 0) {
			this.salary = s;
		}
	}

	public String getHireDate() {
		return hireDate;
	}

	public void setHireDate(String hireDate) {
		this.hireDate = hireDate;
	}

	@Override
	public String toString() {
		// Returns properties of employee.
		return "";
	}
}

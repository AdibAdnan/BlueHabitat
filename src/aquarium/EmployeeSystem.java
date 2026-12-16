package aquarium;

import java.util.ArrayList;

public class EmployeeSystem {
	private ArrayList<Employee> employees = new ArrayList<>();

	public void setEmployeeList(ArrayList<Employee> employeeList) {
		this.employees = employeeList;
	}

	public ArrayList<Employee> getEmployeeList() {
		return employees;
	}

	public boolean addEmployee(Employee e) {
		if (e == null) {
			return false;
		}
		employees.add(e);
		return true;
	}

	public boolean removeEmployee(String id) {
		// Removes the employee with the given ID and returns true.
		return false;
	}

	public Employee searchEmployee(String id) {
		// Searches the employee with the givem ID
		return null;
	}

	public Employee findByEmail(String email) {
		// Searches the employee with the matching email
		return null;
	}

	public String displayEmployees() {
		// Returns each employee's string repres.
		return "";
	}

	public double calculateTotalSalary() {
		double total = 0.0;
		for (Employee employee : employees) {
			total += employee.getSalary();
		}
		return total;
	}
}

package aquarium;

/* This class will represent admins and let them perform special actions */
public class Admin extends Employee {
	private String department;

	public Admin(String name, String email, String password) {
		super(name, email, password, "", 0.0);
		this.department = "";
	}
}

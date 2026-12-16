package aquarium;

public class Personnel extends Employee {
	private String shift;

	public Personnel(String name, String email, String password) {
		super(name, email, password, "", 0.0);
		this.shift = "";
	}
}

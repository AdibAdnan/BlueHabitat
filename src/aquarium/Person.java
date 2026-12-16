package aquarium;

public class Person {
	private static int nextId = 1;
	private static final String PREFIX = "P-";
	private static int countPerson = 0;

	private String id;
	private final String name;
	private final String email;
	private final String password;

	public static int getCountPerson() {
		return countPerson;
	}
	
	public Person(String name, String email, String password) {
		this.id = PREFIX + nextId++;
		countPerson++;
		this.name = name;
		this.email = email;
		this.password = password;
	}

	public String getId() {
		return id;
	}

	// Overrides the temporary ID with the real database ID (PREFIX + dbId) and keeps nextId ahead of it
	public void setDbId(int dbId) {
		this.id = PREFIX + dbId;
		if (dbId >= nextId) {
			nextId = dbId + 1;
		}
	}

	public String getName() {
		return name;
	}

	public String getEmail() {
		return email;
	}

	@Override
	public String toString() {
		// Returns properties of person.
		return "";
	}
}

package application;

public class AquariumSystem {
	private static User currentUser;

	public AquariumSystem() {
		super();
	}

	public static User getCurrentUser() {
		return currentUser;
	}

	public static void setCurrentUser(User currentUser) {
		AquariumSystem.currentUser = currentUser;
	}
}

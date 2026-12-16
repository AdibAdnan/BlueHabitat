package aquarium;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class DatabaseConnector {

	private static final String HOST = "gateway01.eu-central-1.prod.aws.tidbcloud.com";
	private static final String DATABASE = "test";
	private static final String USER = "39GixELsWBEdzaw.root";
	private static final String PASSWORD = "oG3MNP3RsP3tkMD3";

	private static final String URL =
		"jdbc:mysql://" + HOST + ":4000/" + DATABASE
		+ "?sslMode=VERIFY_IDENTITY";

	private static Connection connection = null;

	public static Connection getConnection() throws SQLException {
		if (connection == null || connection.isClosed()) {
			connection = DriverManager.getConnection(URL, USER, PASSWORD);
		}
		return connection;
	}

	public static int parseDbId(String prefixedId) {
		if (prefixedId.contains("-")) {
			return Integer.parseInt(prefixedId.substring(prefixedId.indexOf("-") + 1));
		}
		return Integer.parseInt(prefixedId);
	}

	// Check these methods again
	public static Person findUser(String userType, String email, String password) {
		try {
			Connection conn = getConnection();
			String query = "select user_id,name,email,password, user_type from users where user_type = \""
					+ userType + "\" and email = \"" + email + "\" and password = \"" + password + "\";";
			Statement st = conn.createStatement();
			ResultSet rs = st.executeQuery(query);

			if (rs.next()) {
				int dbId = rs.getInt("user_id");
				String name = rs.getString("name");
				String dbEmail = rs.getString("email");
				String dbPassword = rs.getString("password");
				String dbUserType = rs.getString("user_type");

				Person user = null;
				if (dbUserType.equalsIgnoreCase("admin")) {
					user = new Admin(name, dbEmail, dbPassword);
				} else if (dbUserType.equalsIgnoreCase("personnel")) {
					user = new Personnel(name, dbEmail, dbPassword);
				} else if (dbUserType.equalsIgnoreCase("customer")) {
					user = new Customer(name, dbEmail, dbPassword);
				}
				if (user != null) {
					user.setDbId(dbId);
				}
				return user;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return null;
	}

	public static ArrayList<Person> loadUsers() {
		// TODO: Load all users from DB
		return new ArrayList<>();
	}

	public static ArrayList<Tank> loadTanks() {
		// TODO: Read from tanks table once it exists in DB
		ArrayList<Tank> tanks = new ArrayList<>();

		try {
			Connection conn = getConnection();
			String query = "SELECT DISTINCT tank_id FROM animals";
			Statement st = conn.createStatement();
			ResultSet rs = st.executeQuery(query);

			while (rs.next()) {
				Tank tank = new Tank(50, false);
				tank.setDbId(rs.getInt("tank_id"));
				tanks.add(tank);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return tanks;
	}

	public static ArrayList<Animal> loadAnimals() {
		ArrayList<Animal> animals = new ArrayList<>();

		try {
			Connection conn = getConnection();
			String query = "SELECT * FROM animals";
			Statement st = conn.createStatement();
			ResultSet rs = st.executeQuery(query);

			while (rs.next()) {
				String speciesType = rs.getString("species_type");
				Animal animal = null;

				if (speciesType.equalsIgnoreCase("Fish")) {
					animal = new Fishes(
							rs.getString("species_name"), rs.getString("scientific_name"),
							rs.getDouble("weight"), rs.getString("diet_type"),
							rs.getDouble("min_temp"), rs.getDouble("max_temp"),
							rs.getDouble("min_ph"), rs.getDouble("max_ph"),
							0.0, rs.getString("water_salinity"));
				} else if (speciesType.equalsIgnoreCase("Reptile")) {
					animal = new Reptiles(
							rs.getString("species_name"), rs.getString("scientific_name"),
							rs.getDouble("weight"), rs.getString("diet_type"),
							rs.getDouble("min_temp"), rs.getDouble("max_temp"),
							rs.getDouble("min_ph"), rs.getDouble("max_ph"),
							0.0, rs.getDouble("basking_temp"),
							rs.getDouble("max_time_underwater"), rs.getBoolean("need_dry_land"));
				} else if (speciesType.equalsIgnoreCase("Invertebrate")) {
					animal = new Invertebrates(
							rs.getString("species_name"), rs.getString("scientific_name"),
							rs.getDouble("weight"), rs.getString("diet_type"),
							rs.getDouble("min_temp"), rs.getDouble("max_temp"),
							rs.getDouble("min_ph"), rs.getDouble("max_ph"),
							0.0, rs.getBoolean("isMolting"), 0.0);
				}

				if (animal != null) {
					animal.setDbId(rs.getInt("animal_id"));
					animal.setTankId("T-" + rs.getInt("tank_id"));
					animals.add(animal);
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return animals;
	}

	public static boolean insertAnimal(Animal animal, String tankId) {
		// TODO: Insert animal into DB
		return false;
	}

	public static boolean updateAnimal(Animal animal, String tankId) {
		// TODO: Update animal in DB using parseDbId(animal.getId())
		return false;
	}

	public static boolean deleteAnimal(String animalId) {
		// TODO: Replace with DELETE FROM animals WHERE animal_id = parseDbId(animalId)
		return true;
	}
}

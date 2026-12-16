package application;
import aquarium.AquariumSystem;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
public class BlueHabitatMain extends Application {
	@Override
	public void start(Stage stage) throws Exception {
	AquariumSystem.loadAllData();
	FXMLLoader loader = new FXMLLoader(getClass().getResource("LoginView.fxml"));
	Scene scene = new Scene(loader.load());
	
//	String css = this.getClass().getResource("application.css").toExternalForm();
//	scene.getStylesheets().add(css);
	
	stage.setTitle("Blue Habitat");
	stage.setScene(scene);
	stage.show();
	}
	public static void main(String[] args) {
	launch(args);
}
}
package application;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import aquarium.AquariumSystem;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.PieChart.Data;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class DashboardController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private PieChart chart;

    @FXML
    private Label cutomerCountLabel;

    @FXML
    private Label employeeCountLabel;

    @FXML
    private Label welcomeLabel;

    
    private Parent root;
    private Scene scene;
    private Stage stage;
    @FXML
    void goToAnimalList(ActionEvent event) {
    	try {
			root = FXMLLoader.load(getClass().getResource("AnimalListView.fxml"));
		  } catch (IOException e) {
			e.printStackTrace();
			System.out.println(e.getMessage());

		  }
  		  stage = (Stage)((Node)event.getSource()).getScene().getWindow();
  		  scene = new Scene(root);
  		  stage.setScene(scene);
  		  stage.show();
    }

    @FXML
    void goToEmployeeList(ActionEvent event) {

    }

    @FXML
    void handleLogout(ActionEvent event) {
    	AquariumSystem.logout();
    	try {
			root = FXMLLoader.load(getClass().getResource("LoginView.fxml"));
		  } catch (IOException e) {
			e.printStackTrace();
			System.out.println(e.getMessage());

		  }
  		  stage = (Stage)((Node)event.getSource()).getScene().getWindow();
  		  scene = new Scene(root);
  		  stage.setScene(scene);
  		  stage.show();
    }

    @FXML
    void initialize() {
        assert chart != null : "fx:id=\"chart\" was not injected: check your FXML file 'dashBoard.fxml'.";
        assert cutomerCountLabel != null : "fx:id=\"cutomerCountLabel\" was not injected: check your FXML file 'dashBoard.fxml'.";
        assert employeeCountLabel != null : "fx:id=\"employeeCountLabel\" was not injected: check your FXML file 'dashBoard.fxml'.";
        assert welcomeLabel != null : "fx:id=\"welcomeLabel\" was not injected: check your FXML file 'dashBoard.fxml'.";
        
        ObservableList<Data> list = FXCollections.observableArrayList(
            	new PieChart.Data("Fishes", 25),
            	new PieChart.Data("Reptiles", 60),
            	new PieChart.Data("Invertebrates", 10)
    		);
            
            chart.setData(list);
            
            welcomeLabel.setText("Welcome, "+ AquariumSystem.getCurrentUser().getName());

    }

}

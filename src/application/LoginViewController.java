package application;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import aquarium.AquariumSystem;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.stage.Stage;

public class LoginViewController {

	@FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private RadioButton adminRB;

    @FXML
    private RadioButton customerRB;

    @FXML
    private RadioButton employeeRB;

    @FXML
    private Label errorLabel;

    @FXML
    private ToggleGroup loginAs;

    @FXML
    private PasswordField passwordTF;

    @FXML
    private TextField usernameTF;

    
    private Parent root;
    private Scene scene;
    private Stage stage;
    
    @FXML
    void handleLogin(ActionEvent event) {
    	String user_type = "";
    	if (adminRB.isSelected()) {
    		user_type = "admin";
    	} else if (customerRB.isSelected()) {
    		user_type = "customer";
    	} else if (employeeRB.isSelected()){
    		user_type = "personnel";
    	}
    	
    	if (AquariumSystem.login(usernameTF.getText(), passwordTF.getText(), user_type) != null) {
  		  try {
			root = FXMLLoader.load(getClass().getResource("dashBoard.fxml"));
		  } catch (IOException e) {
			e.printStackTrace();
			System.out.println(e.getMessage());

		  }
  		  stage = (Stage)((Node)event.getSource()).getScene().getWindow();
  		  scene = new Scene(root);
  		  stage.setScene(scene);
  		  stage.show();    		
	  	} else {
	  		System.out.println("Your email or password is wrong. Try again :)");
	  		errorLabel.setVisible(true);
	  	}
    }

    @FXML
    void initialize() {
        assert adminRB != null : "fx:id=\"adminRB\" was not injected: check your FXML file 'LoginView.fxml'.";
        assert customerRB != null : "fx:id=\"customerRB\" was not injected: check your FXML file 'LoginView.fxml'.";
        assert employeeRB != null : "fx:id=\"employeeRB\" was not injected: check your FXML file 'LoginView.fxml'.";
        assert errorLabel != null : "fx:id=\"errorLabel\" was not injected: check your FXML file 'LoginView.fxml'.";
        assert loginAs != null : "fx:id=\"loginAs\" was not injected: check your FXML file 'LoginView.fxml'.";
        assert passwordTF != null : "fx:id=\"passwordTF\" was not injected: check your FXML file 'LoginView.fxml'.";
        assert usernameTF != null : "fx:id=\"usernameTF\" was not injected: check your FXML file 'LoginView.fxml'.";
    }

}




	



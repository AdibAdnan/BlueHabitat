package application;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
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
    	if (usernameTF.getText().equals("admin") && passwordTF.getText().equals("admin")) {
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
	  	} else {
	  		System.out.println("You username or password is wrong");
	  	}
    }

    @FXML
    void initialize() {
        assert adminRB != null : "fx:id=\"adminRB\" was not injected: check your FXML file 'LoginView.fxml'.";
        assert customerRB != null : "fx:id=\"customerRB\" was not injected: check your FXML file 'LoginView.fxml'.";
        assert employeeRB != null : "fx:id=\"employeeRB\" was not injected: check your FXML file 'LoginView.fxml'.";
        assert loginAs != null : "fx:id=\"loginAs\" was not injected: check your FXML file 'LoginView.fxml'.";
        assert passwordTF != null : "fx:id=\"passwordTF\" was not injected: check your FXML file 'LoginView.fxml'.";
        assert usernameTF != null : "fx:id=\"usernameTF\" was not injected: check your FXML file 'LoginView.fxml'.";

    }

}




	



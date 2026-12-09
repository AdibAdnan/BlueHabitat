package application;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ResourceBundle;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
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
    
    public boolean searchUser(String user_type, String email, String password){
    	ObservableList<User> users = FXCollections.observableArrayList();
    	
    	
		try {
			Connection conn = null;
			conn = DatabaseConnection.getConnection();
			
			String query = "select user_id,name,email,password, user_type from users where user_type = \""+ user_type + "\" and email = \""+ email + "\" and password = \"" + password +"\";";
	    	Statement st;
	    	ResultSet rs;
	    	
			st = conn.createStatement();
			rs = st.executeQuery(query);
			
			User user;
			while(rs.next()) {
				user = new User(rs.getInt("user_id"),rs.getString("name"),rs.getString("email"), rs.getString("password"), rs.getString("user_type"));
				if (user != null) {
					AquariumSystem.setCurrentUser(user);
				}
				users.add(user);
			}
		
		} catch (SQLException e) {
			e.printStackTrace();
		}
 	
    	if (users.size() == 1) {
    		return true;
    	} else {
    		return false;
    	}
    }
    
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
    	
    	if (searchUser(user_type,usernameTF.getText(),passwordTF.getText())) {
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




	



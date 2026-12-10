package application;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class AnimalListController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private TextField dietTypeTF;

    @FXML
    private TextField maxPhTF;

    @FXML
    private TextField maxTempTF;

    @FXML
    private TextField minPhTF;

    @FXML
    private TextField minTempTF;

    @FXML
    private TextField scientificNameTF;

    @FXML
    private TextField speciesNameTF;

    @FXML
    private ComboBox<String> speciesTypeCB;

    @FXML
    private TextField tankIdTF;

    @FXML
    private TextField weightTF;
    
    @FXML
    private VBox fishOptions;
    
    @FXML
    private VBox invertebrateOptions;
    
    @FXML
    private VBox reptileOptions;
    
    
    private Parent root;
    private Scene scene;
    private Stage stage;
    
    @FXML
    void goToDashboard(ActionEvent event) {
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
    }

    
    @FXML
    void renderSpeciesOptions(ActionEvent event) {
    	if (speciesTypeCB.getValue() == "Fish") {
    		fishOptions.setVisible(true);
    		invertebrateOptions.setVisible(false);
    		reptileOptions.setVisible(false);
    	} else if (speciesTypeCB.getValue() == "Reptile") {
    		fishOptions.setVisible(false);
    		invertebrateOptions.setVisible(false);
    		reptileOptions.setVisible(true);
    	} else if (speciesTypeCB.getValue() == "Invertebrate") {
    		fishOptions.setVisible(false);
    		invertebrateOptions.setVisible(true);
    		reptileOptions.setVisible(false);
    	}
    }
    
    @FXML
    void initialize() {
        assert dietTypeTF != null : "fx:id=\"dietTypeTF\" was not injected: check your FXML file 'AnimalListView.fxml'.";
        assert maxPhTF != null : "fx:id=\"maxPhTF\" was not injected: check your FXML file 'AnimalListView.fxml'.";
        assert maxTempTF != null : "fx:id=\"maxTempTF\" was not injected: check your FXML file 'AnimalListView.fxml'.";
        assert minPhTF != null : "fx:id=\"minPhTF\" was not injected: check your FXML file 'AnimalListView.fxml'.";
        assert minTempTF != null : "fx:id=\"minTempTF\" was not injected: check your FXML file 'AnimalListView.fxml'.";
        assert scientificNameTF != null : "fx:id=\"scientificNameTF\" was not injected: check your FXML file 'AnimalListView.fxml'.";
        assert speciesNameTF != null : "fx:id=\"speciesNameTF\" was not injected: check your FXML file 'AnimalListView.fxml'.";
        assert speciesTypeCB != null : "fx:id=\"speciesTypeCB\" was not injected: check your FXML file 'AnimalListView.fxml'.";
        assert tankIdTF != null : "fx:id=\"tankIdTF\" was not injected: check your FXML file 'AnimalListView.fxml'.";
        assert weightTF != null : "fx:id=\"weightTF\" was not injected: check your FXML file 'AnimalListView.fxml'.";
        

        ObservableList<String> speciesType = FXCollections.observableArrayList("Fish", "Reptile", "Invertebrate");
        speciesTypeCB.setItems(speciesType);
    }

}

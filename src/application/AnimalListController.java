package application;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import aquarium.Animal;
import aquarium.AquariumSystem;
import aquarium.Fishes;
import aquarium.Invertebrates;
import aquarium.Reptiles;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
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
    private TextField waterSalinityTF;
    

    @FXML
    private TextField baskingTempTF;

    @FXML
    private TextField maxTimeUnderwaterTF;
    
    @FXML
    private RadioButton needDryLandNoRB;

    @FXML
    private RadioButton needDryLandYesRB;
    
    @FXML
    private RadioButton isMoltingNoRB;

    @FXML
    private RadioButton isMoltingYesRB;
    
    @FXML
    private VBox fishOptions;
    
    @FXML
    private VBox invertebrateOptions;
    
    @FXML
    private VBox reptileOptions;
    
    @FXML
    private TableView<Animal> animalListTable;
    
    @FXML
    private TableColumn<Animal, String> animalIdCol;
    
    @FXML
    private TableColumn<Animal, String> speciesNameCol;
    
    @FXML
    private TableColumn<Animal, String> scientificNameCol;
    
    @FXML
    private TableColumn<Animal, String> speciesTypeCol;
    
    @FXML
    private TableColumn<Animal, Double> weightCol;

    @FXML
    private TableColumn<Animal, String> dietTypeCol;

    @FXML
    private TableColumn<Animal, Double> minTempCol;
    
    @FXML
    private TableColumn<Animal, Double> maxTempCol;
    
    @FXML
    private TableColumn<Animal, Double> minPhCol;
    
    @FXML
    private TableColumn<Animal, Double> maxPhCol;
    
    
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
    	if ("Fish".equals(speciesTypeCB.getValue())) {
    		fishOptions.setVisible(true);
    		invertebrateOptions.setVisible(false);
    		reptileOptions.setVisible(false);
    	} else if ("Reptile".equals(speciesTypeCB.getValue())) {
    		fishOptions.setVisible(false);
    		invertebrateOptions.setVisible(false);
    		reptileOptions.setVisible(true);
    	} else if ("Invertebrate".equals(speciesTypeCB.getValue())) {
    		fishOptions.setVisible(false);
    		invertebrateOptions.setVisible(true);
    		reptileOptions.setVisible(false);
    	}
    }
    
    public ObservableList<Animal> getAnimalList(){
    	return FXCollections.observableArrayList(AquariumSystem.getAnimalList());
    }
    
    public void showAnimalList() {
    	ObservableList<Animal> animalList = getAnimalList();
    	
    	animalIdCol.setCellValueFactory(new PropertyValueFactory<Animal,String>("id"));
    	speciesNameCol.setCellValueFactory(new PropertyValueFactory<Animal,String>("speciesName"));
    	scientificNameCol.setCellValueFactory(new PropertyValueFactory<Animal,String>("scientificName"));
    	speciesTypeCol.setCellValueFactory(new PropertyValueFactory<Animal,String>("speciesType"));
    	weightCol.setCellValueFactory(new PropertyValueFactory<Animal,Double>("weight"));
    	dietTypeCol.setCellValueFactory(new PropertyValueFactory<Animal,String>("dietType"));
    	minTempCol.setCellValueFactory(new PropertyValueFactory<Animal,Double>("minTemperature"));
    	maxTempCol.setCellValueFactory(new PropertyValueFactory<Animal,Double>("MaxTemperature"));
    	minPhCol.setCellValueFactory(new PropertyValueFactory<Animal,Double>("minPhLevel"));
    	maxPhCol.setCellValueFactory(new PropertyValueFactory<Animal,Double>("maxPhLevel"));
    	
    	
    	animalListTable.setItems(animalList);
    }
   
    
    @FXML
    void handleRemoveBtn(ActionEvent event) {
    	Animal selectedAnimal = animalListTable.getSelectionModel().getSelectedItem();
    	
    	if (selectedAnimal != null) {
    		AquariumSystem.removeAnimal(selectedAnimal.getId());
        	showAnimalList();
    	}

    }
    
    @FXML
    void handleRowSelect(MouseEvent event) {
    	Animal animal = animalListTable.getSelectionModel().getSelectedItem();
    	if (animal == null) {
    		return;
    	}
    	
    	speciesNameTF.setText(animal.getSpeciesName());
    	scientificNameTF.setText(animal.getScientificName());
    	weightTF.setText(animal.getWeight() + "");
    	dietTypeTF.setText(animal.getDietType());
    	minTempTF.setText(animal.getMinTemperature() + "");
    	maxTempTF.setText(animal.getMaxTemperature() + "");
    	minPhTF.setText(animal.getMinPhLevel() + "");
    	maxPhTF.setText(animal.getMaxPhLevel() + "");
    	speciesTypeCB.setValue(animal.getSpeciesType());
    	tankIdTF.setText(animal.getTankId() + "");
    	
    	if (animal.getSpeciesType().equalsIgnoreCase("Fish")) {
    		waterSalinityTF.setText(((Fishes)animal).getWaterSalinity());
    	} else if (animal.getSpeciesType().equalsIgnoreCase("Reptile")) {
    		baskingTempTF.setText(((Reptiles)animal).getBaskingTemperature() + "");
    		maxTimeUnderwaterTF.setText(((Reptiles)animal).getMaxTimeUnderwater() + "");
    		
    		if (((Reptiles)animal).isRequiresDryLand()){
    			needDryLandYesRB.setSelected(true);
    			needDryLandNoRB.setSelected(false);
    		} else {
    			needDryLandYesRB.setSelected(false);
    			needDryLandNoRB.setSelected(true);
    		}
    	} else if (animal.getSpeciesType().equalsIgnoreCase("Invertebrate")) {
    		if (((Invertebrates)animal).isMolting()){
    			isMoltingYesRB.setSelected(true);
    			isMoltingNoRB.setSelected(false);
    		} else {
    			isMoltingYesRB.setSelected(false);
    			isMoltingNoRB.setSelected(true);
    		}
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
        
        showAnimalList();
    }

}

package application;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ResourceBundle;

import animal_classes.Animal;
import animal_classes.Fish;
import animal_classes.Invertebrate;
import animal_classes.Reptile;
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
    private TableColumn<Animal, Integer> animalIdCol;
    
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
    	if (speciesTypeCB.getValue().equalsIgnoreCase("Fish")) {
    		fishOptions.setVisible(true);
    		invertebrateOptions.setVisible(false);
    		reptileOptions.setVisible(false);
    	} else if (speciesTypeCB.getValue().equalsIgnoreCase("Reptile")) {
    		fishOptions.setVisible(false);
    		invertebrateOptions.setVisible(false);
    		reptileOptions.setVisible(true);
    	} else if (speciesTypeCB.getValue().equalsIgnoreCase("Invertebrate")) {
    		fishOptions.setVisible(false);
    		invertebrateOptions.setVisible(true);
    		reptileOptions.setVisible(false);
    	}
    }
    
    public ObservableList<Animal> getAnimalList(){
    	ObservableList<Animal> animalList = FXCollections.observableArrayList();
    	
    	
		try {
			Connection conn = null;
			conn = DatabaseConnection.getConnection();
			
			String query = "SELECT * FROM animals";
	    	Statement st;
	    	ResultSet rs;
	    	
			st = conn.createStatement();
			rs = st.executeQuery(query);
			
			Animal animal = null;
			while(rs.next()) {
				String species_type = rs.getString("species_type");
				if (species_type.equalsIgnoreCase("Fish")) {
					animal = new Fish(rs.getInt("animal_id"),rs.getString("species_name"), rs.getString("scientific_name"), rs.getDouble("weight"), rs.getString("diet_type"), rs.getDouble("min_temp"), rs.getDouble("max_temp"), rs.getDouble("min_ph"), rs.getDouble("max_ph"),rs.getString("water_salinity"), rs.getInt("tank_id"));
				} else if (species_type.equalsIgnoreCase("Reptile")) {
					animal = new Reptile(rs.getInt("animal_id"),rs.getString("species_name"), rs.getString("scientific_name"), rs.getDouble("weight"), rs.getString("diet_type"), rs.getDouble("min_temp"), rs.getDouble("max_temp"), rs.getDouble("min_ph"), rs.getDouble("max_ph"),rs.getDouble("basking_temp"), rs.getDouble("max_time_underwater"), rs.getBoolean("need_dry_land"), rs.getInt("tank_id"));
				} else if (species_type.equalsIgnoreCase("Invertebrate")) {
					animal = new Invertebrate(rs.getInt("animal_id"),rs.getString("species_name"), rs.getString("scientific_name"), rs.getDouble("weight"), rs.getString("diet_type"), rs.getDouble("min_temp"), rs.getDouble("max_temp"), rs.getDouble("min_ph"), rs.getDouble("max_ph"),rs.getBoolean("isMolting"), rs.getInt("tank_id"));
				}
				
				animalList.add(animal);
			}
		
		} catch (SQLException e) {
			e.printStackTrace();
		}
 	
    	return animalList;
    }
    
    public void showAnimalList() {
    	ObservableList<Animal> animalList = getAnimalList();
    	
    	animalIdCol.setCellValueFactory(new PropertyValueFactory<Animal,Integer>("id"));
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
        	String query = "DELETE FROM animals WHERE animal_id = '" +  selectedAnimal.getId() +"'" ;
    		executeQuery(query);
        	showAnimalList();
    	}

    }
    

    @FXML
    void handleAddBtn(ActionEvent event) {
    	System.out.println("added");
    	String query = "INSERT INTO animals ("
    			+ "    species_name,"
    			+ "    scientific_name,\r\n"
    			+ "    weight,\r\n"
    			+ "    diet_type,\r\n"
    			+ "    min_temp,\r\n"
    			+ "    max_temp,\r\n"
    			+ "    min_ph,\r\n"
    			+ "    max_ph,\r\n"
    			+ "    tank_id,\r\n"
    			+ "    species_type,\r\n"
    			+ "    water_salinity,\r\n"
    			+ "    basking_temp,\r\n"
    			+ "    max_time_underwater,\r\n"
    			+ "    need_dry_land,\r\n"
    			+ "    isMolting\r\n"
    			+ ") VALUES (\r\n"
    			+ "    ' "+ speciesNameTF.getText() +"',\r\n"
    			+ "    ' " + scientificNameTF.getText() + "',\r\n"
    			+ "    "+ weightTF.getText() +",\r\n"
    			+ "    '"+ dietTypeTF.getText() +"',\r\n"
    			+ "    "+ minTempTF.getText() +",\r\n"
    			+ "    "+ maxTempTF.getText() +",\r\n"
    			+ "    "+ minPhTF.getText() +",\r\n"
    			+ "    "+ maxPhTF.getText() +",\r\n"
    			+ "    "+ tankIdTF.getText() +",\r\n";
    			
    			
    			if (speciesTypeCB.getValue().equalsIgnoreCase("Fish")) {
        			query += "    '" + speciesTypeCB.getValue() +"',\r\n"
        	    			+ "    '" + waterSalinityTF.getText() +"',\r\n"
        	    			+ "    NULL,\r\n"
        	    			+ "    NULL,\r\n"
        	    			+ "    NULL,\r\n"
        	    			+ "    NULL\r\n"
        	    			+ ")";
    			} else if (speciesTypeCB.getValue().equalsIgnoreCase("Invertebrate")) {
    				query += "    'Invertebrate',\r\n"
    						+ "    NULL,\r\n"
    						+ "    NULL,\r\n"
    						+ "    NULL,\r\n"
    						+ "    NULL,\r\n"
    						+ "    "+ isMoltingYesRB.isSelected() +"\r\n"
    						+ ");"; 
    			} else if (speciesTypeCB.getValue().equalsIgnoreCase("Reptile")) {
    				query += "    'Reptile',\r\n"
    						+ "    NULL,\r\n"
    						+ "    " + baskingTempTF.getText() +",\r\n"
    						+ "    " + maxTimeUnderwaterTF.getText() +",\r\n"
    						+ "    " + needDryLandYesRB.isSelected() +",\r\n"
    						+ "    NULL\r\n"
    						+ ")";
    			}

    	
    
    			
		executeQuery(query);
    	showAnimalList();
    }
    
    @FXML
    void handleRowSelect(MouseEvent event) {
    	Animal animal = animalListTable.getSelectionModel().getSelectedItem();
    	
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
    		waterSalinityTF.setText(((Fish)animal).getWaterSalinity());
    	} else if (animal.getSpeciesType().equalsIgnoreCase("Reptile")) {
    		baskingTempTF.setText(((Reptile)animal).getBaskingTemperature() + "");
    		maxTimeUnderwaterTF.setText(((Reptile)animal).getMaxTimeUnderwater() + "");
    		
    		if (((Reptile)animal).isRequiresDryLand()){
    			needDryLandYesRB.setSelected(true);
    			needDryLandNoRB.setSelected(false);
    		} else {
    			needDryLandYesRB.setSelected(false);
    			needDryLandNoRB.setSelected(true);
    		}
    	} else if (animal.getSpeciesType().equalsIgnoreCase("Invertebrate")) {
    		if (((Invertebrate)animal).isMolting()){
    			isMoltingYesRB.setSelected(true);
    			isMoltingNoRB.setSelected(false);
    		} else {
    			isMoltingYesRB.setSelected(false);
    			isMoltingNoRB.setSelected(true);
    		}
    	}
    	
    }
    
    private void executeQuery(String query) {
    	try {
			Connection conn = DatabaseConnection.getConnection();
			Statement st = conn.createStatement();
			st.executeUpdate(query);
		} catch (SQLException e) {
			e.printStackTrace();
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

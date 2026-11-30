package application;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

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
    private ComboBox<?> speciesTypeCB;

    @FXML
    private TextField tankIdTF;

    @FXML
    private TextField weightTF;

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
        


    }

}

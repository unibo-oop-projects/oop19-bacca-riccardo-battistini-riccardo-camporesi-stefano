package view.controllers;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.stage.Stage;
import view.mediator.ControllerMediator;

import static model.ModelConstraints.Weather;

public final class ChoiceController implements Initializable {

    @FXML
    private ComboBox<Integer> nroads;
    @FXML
    private ComboBox<Integer> nlanes;
    @FXML
    private ComboBox<Weather> weather;
    @FXML
    private Button closeButton;

    public void confirmParameters() {
        ControllerMediator.getInstance().controlPanelControllerConfirmedWizardParameters(this);
        closeWizard();
    }

    public void closeWizard() {
        Stage stage = (Stage) closeButton.getScene().getWindow();
        stage.close();
    }

    /**
     * @param location
     * @param resources
     */
    public void initialize(final URL location, final ResourceBundle resources) {
        ObservableList<Integer> list = FXCollections.observableArrayList(1, 2);
        ObservableList<Weather> conditions = FXCollections.observableArrayList(Weather.CLOUDY, Weather.RAINY, Weather.SUNNY);
        nroads.setItems(list);
        nlanes.setItems(list);
        weather.setItems(conditions);
    }

    /**
     * @return the nroads
     */
    public Integer getNroads() {
        return nroads.getValue();
    }

    /**
     * @return the nlanes
     */
    public Integer getNlanes() {
        return nlanes.getValue();
    }

    /**
     * @return the weather
     */
    public Weather getWeather() {
        return weather.getValue();
    }

}


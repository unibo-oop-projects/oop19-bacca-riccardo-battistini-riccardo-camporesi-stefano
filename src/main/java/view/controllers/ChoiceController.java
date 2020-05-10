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

public final class ChoiceController implements Initializable {

    @FXML
    private ComboBox<Integer> nroads;

    @FXML
    private ComboBox<Integer> nlanes;
    @FXML
    private Button closeButton;

    public void confirmParameters() {
        ControllerMediator.getInstance().controlPanelControllerConfirmedWizardParameters(this);
        this.closeWizard();
    }

    public void closeWizard() {
        final Stage stage = (Stage) this.closeButton.getScene().getWindow();
        stage.close();
    }

    /**
     * @param location
     * @param resources
     */
    @Override
    public void initialize(final URL location, final ResourceBundle resources) {
        final ObservableList<Integer> list = FXCollections.observableArrayList(1, 2);
        this.nroads.setItems(list);
        this.nlanes.setItems(list);
    }

    /**
     * @return the nroads
     */
    public Integer getNroads() {
        return this.nroads.getValue();
    }

    /**
     * @return the nlanes
     */
    public Integer getNlanes() {
        return this.nlanes.getValue();
    }

}

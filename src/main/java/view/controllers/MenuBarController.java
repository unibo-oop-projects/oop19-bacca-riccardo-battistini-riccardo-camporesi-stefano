package view.controllers;

import java.io.File;
import java.io.IOException;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Menu;
import javafx.stage.Stage;
import model.ScenarioParameters;
import view.mediator.ControllerMediator;
import view.utils.DialogManager;
import view.utils.FileChooserClass;

public class MenuBarController {

    @FXML
    private Stage primaryStage;

    @FXML
    private Menu recent;

    private ScenarioParameters parametersInstance;

    private static final DialogManager MANAGER = new DialogManager();

    private FileChooserClass filechooser = new FileChooserClass(this);

    /**
     * @throws IOException 
     * @sets the configuration file selected by the user
     */
    public void openFile() throws IOException {
        MANAGER.getDialogfactory().fileChooser(new IOException(), this).show();
    }

    /**
     * @open the selected file
     * @param file
     */
    public void openRecent(final File file) {
        filechooser.openRecent(file);
    }

    /**
     * @clears the recent list of files
     */
    @FXML
    public void clear() {
        recent.getItems().clear();
        filechooser.clearRecents();
    }

    /**
     * @exit the simulation
     */
    @FXML
    public void quit() {
        Platform.exit();
        System.exit(0);
    }

    public void goOnce() {
        /*Battistini will implement this method will act on the complete time of the simulation*/
    }

    public final void resetParameters() {
        ControllerMediator.getInstance().controlPanelControllerOperateOn();
    }

    public final void doSomething(final ScenarioParameters parametersInstance) {
        this.parametersInstance = parametersInstance;
    }

    public final Stage getStage() {
        return this.primaryStage;
    }

    public final Menu getRecent() {
        return this.recent;
    }

    public final ScenarioParameters getParametersInstance() {
        return this.parametersInstance;
    }
}

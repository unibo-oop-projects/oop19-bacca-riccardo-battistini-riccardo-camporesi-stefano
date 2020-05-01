package view.controllers;

import java.io.File;
import java.io.IOException;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Menu;
import javafx.stage.Stage;
import view.mediator.ControllerMediator;
import view.utils.ViewParameters;

public class MenuBarController {

    @FXML
    private Stage primaryStage;

    @FXML
    private Menu recent;

    private ViewParameters viewParam;

    /**
     * @throws IOException 
     * @sets the configuration file selected by the user
     */
    public void openFile() throws IOException {
        ControllerMediator.getInstance().controlPanelControllerOperateOn();
    }

    /**
     * @open the selected file
     * @param file
     */
    public void openRecent(final File file) {
        //da cavare
    }

    /**
     * @clears the recent list of files
     */
    @FXML
    public void clear() {
        //da cavare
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
        ControllerMediator.getInstance().controlPanelControllerResetParameters();
    }

    /**
     * @return the viewParam
     */
    public ViewParameters getViewParam() {
        return viewParam;
    }

    /**
     * @param viewParam the viewParam to set
     */
    public void setViewParam(final ViewParameters viewParam) {
        this.viewParam = viewParam;
    }

    public void doSomething() {

    }

}

package view.controllers;

import java.io.IOException;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Menu;
import javafx.stage.Stage;
import view.mediator.ControllerMediator;

public class MenuBarController {

    @FXML
    private Stage primaryStage;

    @FXML
    private Menu recent;

    /**
     * @throws IOException
     * @sets the configuration file selected by the user
     */
    public void openFile() throws IOException {
        ControllerMediator.getInstance().controlPanelControllerOperateOn();
    }

    /**
     * @exit the simulation
     */
    @FXML
    public void quit() {
        Platform.exit();
        System.exit(0);
    }

    public final void resetParameters() {
        ControllerMediator.getInstance().controlPanelControllerResetParameters();
    }

    public void doSomething() {

    }

}

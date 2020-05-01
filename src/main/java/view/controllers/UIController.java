package view.controllers;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import view.mediator.ControllerMediator;
import view.utils.ViewParameters;

/**
 * The Controller related to the layout.fxml GUI.
 * 
 */
public class UIController implements Initializable {

    private ViewParameters viewParam = new ViewParameters();

    @FXML
    private ControlPanelController controlController;

    @FXML
    private MenuBarController menuController;

    @FXML
    private SimTabController simTabController;

    public final void initialize(final URL location, final ResourceBundle resources) {
        menuController.setViewParam(viewParam);
        controlController.setViewParam(viewParam);
        simTabController.setViewParam(viewParam);
        ControllerMediator.getInstance().registerMenuBarController(menuController);
        ControllerMediator.getInstance().registerControlPanelController(controlController);
    }
}










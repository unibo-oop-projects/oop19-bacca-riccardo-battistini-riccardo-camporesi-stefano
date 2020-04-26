package view.controllers;

import javafx.fxml.FXML;
import view.mediator.ControllerMediator;

/**
 * The Controller related to the layout.fxml GUI.
 * 
 */
public class UIController {

    @FXML
    private ControlPanelController controlController = new ControlPanelController();

    @FXML
    private MenuBarController menuController = new MenuBarController();

    @FXML
    private SimTabController simTabController = new SimTabController();

    public final void initialize() {
        ControllerMediator.getInstance().registerMenuBarController(menuController);
        ControllerMediator.getInstance().registerControlPanelController(controlController);
    }
}










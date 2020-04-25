package controller;

import javafx.fxml.FXML;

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

    @FXML
    private StatsController statsController = new StatsController();

    public final void initialize() {
        ControllerMediator.getInstance().registerMenuBarController(menuController);
        ControllerMediator.getInstance().registerControlPanelController(controlController);
     }


}










package view.mediator;

import model.ScenarioParameters;
import view.controllers.ControlPanelController;
import view.controllers.MenuBarController;

public interface IMediateControllers {

    /**
     * 
     * @param controller
     */
    void registerMenuBarController(MenuBarController controller);

    /**
     * 
     * @param controller
     */
    void registerControlPanelController(ControlPanelController controller);

    /**
     * @param parameters
     */
    void menuBarControllerDoSomething(ScenarioParameters parameters);

    /**
     * 
     */
    void controlPanelControllerOperateOn();
}

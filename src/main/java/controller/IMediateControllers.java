package controller;

import model.ScenarioParameters;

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

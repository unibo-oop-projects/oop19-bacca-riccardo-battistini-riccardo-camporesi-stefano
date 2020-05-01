package view.mediator;

import java.io.IOException;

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
     *
     */
    void menuBarControllerDoSomething();

    /**
     * 
     */
    void controlPanelControllerOperateOn() throws IOException;
}

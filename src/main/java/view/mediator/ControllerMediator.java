package view.mediator;

import model.ScenarioParameters;
import view.controllers.ControlPanelController;
import view.controllers.MenuBarController;

public class ControllerMediator implements IMediateControllers {

    private MenuBarController menuBarController;
    private ControlPanelController controlPanelController;

    /**
     * @param controller
     */
    public void registerMenuBarController(final MenuBarController controller) {
        menuBarController = controller;

    }

    /**
     * @param controller
     */
    public void registerControlPanelController(final ControlPanelController controller) {
        controlPanelController = controller;

    }

    /**
     * @param parameters
     */
    public void menuBarControllerDoSomething(final ScenarioParameters parameters) {
        menuBarController.doSomething(parameters);

    }

    /**
     * 
     */
    public void controlPanelControllerOperateOn() {
        controlPanelController.operateOn();

    }

    public static ControllerMediator getInstance() {
        return ControllerMediatorHolder.INSTANCE;
    }

    private static class ControllerMediatorHolder {
        private static final ControllerMediator INSTANCE = new ControllerMediator();
    }

}

package view.mediator;

import java.io.IOException;

import view.controllers.ChoiceController;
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
     * 
     */
    public void menuBarControllerDoSomething() {
        menuBarController.doSomething();
    }

    /**
     * @throws IOException 
     * 
     */
    public void controlPanelControllerOperateOn() throws IOException {
        controlPanelController.operateOn();

    }

    public final void controlPanelControllerConfirmedWizardParameters(final ChoiceController controller) {
        controlPanelController.confirmWizardParameters(controller);
    }

    public final void controlPanelControllerResetParameters() {
        controlPanelController.resetParameters();
    }

    public static ControllerMediator getInstance() {
        return ControllerMediatorHolder.INSTANCE;
    }

    private static class ControllerMediatorHolder {
        private static final ControllerMediator INSTANCE = new ControllerMediator();
    }

}

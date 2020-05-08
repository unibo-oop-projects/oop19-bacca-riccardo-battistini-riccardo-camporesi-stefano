package view.mediator;

import java.io.IOException;

import view.controllers.ChoiceController;
import view.controllers.ControlPanelController;
import view.controllers.MenuBarController;
import view.controllers.UIController;

public class ControllerMediator implements IMediateControllers {

    private MenuBarController menuBarController;
    private ControlPanelController controlPanelController;
    private UIController uiController;

    /**
     * @param controller
     * used to register MenuBarController into the mediator
     */
    public void registerMenuBarController(final MenuBarController controller) {
        menuBarController = controller;

    }

    /**
     * @param controller
     * used to register controlPanelController into the mediator
     */
    public void registerControlPanelController(final ControlPanelController controller) {
        controlPanelController = controller;
    }

    /**
     * @param controller
     * used to register UIController into the mediator
     */
    public void registerUIController(final UIController controller) {
        uiController = controller;
    }

    /**
     * ControlPanel can call this method.
     * to tell menuBar to do something
     */
    public void menuBarControllerDoSomething() {
        menuBarController.doSomething();
    }

    /**
     * @throws IOException 
     * this method is called from menuBar, and tells controlPanel to operate on something
     */
    public void controlPanelControllerOperateOn() throws IOException {
        controlPanelController.operateOn();

    }

    /**
     * this method is called from wizard controller,and tells controlPanel to confirm some parameters.
     * @param controller
     */
    public final void controlPanelControllerConfirmedWizardParameters(final ChoiceController controller) {
        controlPanelController.confirmWizardParameters(controller);
    }

    /**
     * this method is called from menuBar and tells controlPanel to reset simulation parameters.
     */
    public final void controlPanelControllerResetParameters() {
        controlPanelController.resetParameters();
    }

    /**
     * this method is called from controlPanel and tells UIController to create scenario instance.
     */
    public final void createScenarioInstance() {
        this.uiController.createScenarioInstance();
    }


    /**
     * @return a new mediator instance
     */
    public static ControllerMediator getInstance() {
        return ControllerMediatorHolder.INSTANCE;
    }

    /**
     * @create a new ControllerMediator instance
     */
    private static class ControllerMediatorHolder {
        private static final ControllerMediator INSTANCE = new ControllerMediator();
    }

}

package controller;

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

package controller;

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
    void controlPanelControllerOperateOn();
}

package view;

import controller.Controller;
import view.loader.scenefactory.SceneFactory;
import view.utils.dialog.DialogFactory;
import view.utils.observer.Observer;

/**
 * Interface describing the View of the application.
 * It observes the {@link UIController}.
 * Tells the {@link Controller} about changes in the parameters
 * and is told by the controller to render the simulation.
 */
public interface View extends Observer {

    /**
     * Loads the main scene.
     * @param controller The controller of the application
     */ 
    void launch(Controller controller);

    /**
     * Tells the view to tell the controller to load the scenario
     * from the current available parameters.
     */
    void loadScenario();

    /**
     * Tells the view to create the background.
     */
    void initView();

    /**
     * Tells the view to draw the current state of the game.
     */
    void render();

    /**
     * Loads new stages on request.
     * @return The sceneFactory
     */
    SceneFactory getStageFactory();

    /**
     * Loads new dialogs on request.
     * @return The dialogFactory
     */
    DialogFactory getDialogFactory();
}


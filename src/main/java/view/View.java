package view;

import view.loader.scenefactory.SceneFactory;
import view.utils.dialog.DialogFactory;

/**
 * Interface describing the View of the application.
 */
public interface View {

    /**
     * Loads the main scene.
     */ 
    void launch();

    /**
     * Tells the view to draw the current state of the game.
     */
    void render();

    /**
     * Loads new stages on request.
     * @return the sceneFactory
     */
    SceneFactory getStageFactory();

    /**
     * Loads new dialogs on request.
     * @return the dialogFactory
     */
    DialogFactory getDialogFactory();
}


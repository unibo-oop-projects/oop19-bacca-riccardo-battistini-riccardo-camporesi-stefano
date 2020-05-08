package view;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import utils.Log;
import view.controllers.UIController;
import view.loader.stagefactory.StageFactory;
import view.utils.dialog.DialogFactory;
import view.utils.images.ImageManager;

import java.io.IOException;

import controller.Controller;

import static view.utils.ViewConstraints.TITLE;
import static view.utils.ViewConstraints.MAIN_SCENE_PATH;

/**
 * Concrete implementation of the View.
 */
public class ViewImpl implements View {

    private Controller controller;
    private final Stage stage;
    private final StageFactory sceneFactory;
    private final DialogFactory dialogFactory;
    private final ImageManager imageManager;
    private UIController mainController;
    private final FXMLLoader loader;

    public ViewImpl(final Stage stageToLoad) {
        loader = new FXMLLoader(getClass().getResource(MAIN_SCENE_PATH));
        stage = stageToLoad;
        sceneFactory = new StageFactory();
        dialogFactory = new DialogFactory();
        imageManager = ImageManager.getImageLoaderInstance();

    }

    /**
     * {@inheritDoc} 
     */
    @Override
    public void launch(final Controller controller) {
        this.controller = controller;
        this.loadMainScene();
        this.setMainController();
    }

    private void loadMainScene() {
        final Parent root;
        final Scene scene; 

        stage.setResizable(false);
        stage.setTitle(TITLE);
        stage.getIcons().addAll(imageManager.getIconsList());

        try {
            root = loader.load();
            scene = new Scene(root);
            stage.setScene(scene);
        } catch (IOException e) {
            Log.getConsoleLogger().error("Failed loading main scene from {}",
                    MAIN_SCENE_PATH, e);
        }
        stage.show();
    }

    private void setMainController() {
        mainController = (UIController) loader.getController();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void initView() {
        mainController.initUIController(this);
    }

    /**
     * {@inheritDoc} 
     */
    @Override
    public void render() {
        mainController.render();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public StageFactory getStageFactory() {
        return sceneFactory;
    }

    /**
     * {@inheritDoc} 
     */
    @Override
    public DialogFactory getDialogFactory() {
        return dialogFactory;
    }

    /**
     * This method is called by {@link UIController} when
     * the user changes some parameters.
     */
    @Override
    public void update() {
        mainController.getUpdate(this); //! TODO Why "this" is necessary?
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void loadScenario() {
        controller.loadSimulation();
    }

}

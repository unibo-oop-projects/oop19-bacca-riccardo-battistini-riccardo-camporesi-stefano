package view;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import utils.Log;
import view.loader.scenefactory.SceneFactory;
import view.utils.dialog.DialogFactory;
import view.utils.images.ImageManager;

import java.io.IOException;

import static view.utils.ViewConstraints.TITLE;
import static view.utils.ViewConstraints.MAIN_SCENE_PATH;

/**
 * Concrete implementation of the View.
 */
public class ViewImpl implements View {

    private final Stage stage;
    private final SceneFactory sceneFactory;
    private final DialogFactory dialogFactory;
    private final ImageManager imageManager;

    public ViewImpl(final Stage stageToLoad) {
        stage = stageToLoad;
        sceneFactory = new SceneFactory();
        dialogFactory = new DialogFactory();
        imageManager = ImageManager.getImageLoaderInstance();
    }

    /**
     * {@inheritDoc} 
     */
    @Override
    public void launch() {
        stage.setResizable(false);
        stage.setTitle(TITLE);
        stage.getIcons().addAll(imageManager.getIconsList());
        loadMainScene();
    }

    private void loadMainScene() {
        try {
            Parent root;
            root = FXMLLoader.load(ClassLoader.getSystemResource(MAIN_SCENE_PATH));
            final Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            Log.getConsoleLogger().error("Failed loading main scene from {}", MAIN_SCENE_PATH, e);
        }
    }

    /**
     * {@inheritDoc} 
     */
    @Override
    public void render() {
        /*Platform.runLater(() -> {
        });*/
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public SceneFactory getStageFactory() {
        return sceneFactory;
    }

    /**
     * {@inheritDoc} 
     */
    @Override
    public DialogFactory getDialogFactory() {
        return dialogFactory;
    }
}

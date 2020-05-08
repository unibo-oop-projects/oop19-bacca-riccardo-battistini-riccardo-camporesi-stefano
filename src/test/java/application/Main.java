package application;

import controller.Controller;
import controller.ControllerImpl;
import javafx.application.Application;
import javafx.stage.Stage;
import view.View;
import view.ViewImpl;

/** 
 * This class represent the Main class of the JavaFX-based application.
 */ 
public final class Main extends Application {


    @Override
    public void start(final Stage stage) throws Exception {
        final View view = new ViewImpl(stage);
        final Controller controller = new ControllerImpl(view);
        view.launch(controller);
    }

    /**
     * 
     * @param args unused
     */
    public static void main(final String[] args) {
        launch();
    }

}

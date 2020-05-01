package view.utils.dialog;

import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

public class DialogFactory {


    public final Dialog fileContentNotRecognized(final Exception ex) {
        return new Dialog() {
            private final Alert alert = new Alert(AlertType.WARNING);

            @Override
            public void show() {
                alert.setTitle("WARNING");
                alert.setHeaderText("The simulation has ended !");
                alert.setContentText("if you click the button below you will be redirected to the home screen of the simulation");

                alert.showAndWait();
                //afeter this dialog, the simulation will be completeley resetted
            }
        };
    }

}










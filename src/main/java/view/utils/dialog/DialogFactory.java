package view.utils.dialog;

import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

public class DialogFactory {

    public final Dialog fileContentNotRecognized(final Exception ex) {
        return new Dialog() {
            private final Alert alert = new Alert(AlertType.WARNING);

            @Override
            public void show() {
                this.alert.setTitle("WARNING");
                this.alert.setHeaderText("The simulation has ended !");
                this.alert.setContentText(
                        "if you click the button below you will be redirected to the home screen of the simulation");

                this.alert.showAndWait();
                // after this dialog, the simulation will be completely resetted
            }
        };
    }

}

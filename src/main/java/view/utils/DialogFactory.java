package view.utils;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Optional;

import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonBar.ButtonData;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import view.controllers.MenuBarController;

public class DialogFactory {

    public final Dialog fileContentNotRecognized(final Exception ex) {
        return new Dialog() {
            private final Alert alert = new Alert(AlertType.ERROR);

            @Override
            public void show() {
                alert.setTitle("Fatal Error");
                alert.setHeaderText("Loader has stopped working");
                alert.setContentText("Oooops something went wrong while loading the selected file !");

                final StringWriter sw = new StringWriter();
                final PrintWriter pw = new PrintWriter(sw);
                ex.printStackTrace(pw);
                final String exceptionText = sw.toString();

                final TextArea textArea = new TextArea(exceptionText);
                textArea.setEditable(false);
                textArea.setWrapText(true);
                textArea.setMaxWidth(Double.MAX_VALUE);
                textArea.setMaxHeight(Double.MAX_VALUE);

                final Label label = new Label("Exception thrown: " + ex.getClass().getName());

                final GridPane expContent = new GridPane();
                GridPane.setVgrow(textArea, Priority.ALWAYS);
                GridPane.setHgrow(textArea, Priority.ALWAYS);
                expContent.setMaxWidth(Double.MAX_VALUE);
                expContent.add(label, 0, 0);
                expContent.add(textArea, 0, 1);
                alert.getDialogPane().setExpandableContent(expContent);
                alert.showAndWait();
            }
        };
    }

    public final Dialog fileChooser(final Exception ex, final MenuBarController controller) {
        return new Dialog() {
            private final Alert alert = new Alert(AlertType.CONFIRMATION);
            private FileChooserClass filechooser = new FileChooserClass(controller);

            @Override
            public void show() {
                alert.setTitle("Please select config file");
                alert.setHeaderText("You can choose two pre-made configurations /nor search for something new into your pc");
                alert.setContentText("Choose your option");

                ButtonType firstPreMadeFile = new ButtonType("Two lane for each road");
                ButtonType secondPreMadeFile = new ButtonType("One lane for each road");
                ButtonType selectNewFile = new ButtonType("Open new file");
                ButtonType buttonTypeCancel = new ButtonType("Cancel", ButtonData.CANCEL_CLOSE);

                alert.getButtonTypes().setAll(firstPreMadeFile, secondPreMadeFile, selectNewFile, buttonTypeCancel);

                Optional<ButtonType> result = alert.showAndWait();
                if (result.get() == firstPreMadeFile) {
                    // ... user chose "One"
                    try {
                        filechooser.twoLaneSim();
                    } catch (IOException e) {
                        // TODO Auto-generated catch block
                        e.printStackTrace();
                    }
                } else if (result.get() == secondPreMadeFile) {
                    try {
                        filechooser.oneLaneSim();
                    } catch (IOException e) {
                        // TODO Auto-generated catch block
                        e.printStackTrace();
                    }
                } else if (result.get() == selectNewFile) {
                    filechooser.selectNewFile();
                }
            }
        };
    }
}

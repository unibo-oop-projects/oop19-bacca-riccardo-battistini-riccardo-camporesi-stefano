package view.loader.stagefactory;

import java.io.IOException;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class StageFactory {

    /**
     * {@inheritDoc}
     * @return
     * @throws IOException
     */
    public final StageLoader wizardLoader() throws IOException {
        return new StageLoader() {

            @Override
            public void load() throws IOException {
                final Parent root = FXMLLoader.load(ClassLoader.getSystemResource("layouts/choiceDialog.fxml"));
                final Stage choiceStage = new Stage();
                choiceStage.setTitle("Please select those parameters");
                choiceStage.setScene(new Scene(root, choiceStage.getHeight(), choiceStage.getWidth()));
                choiceStage.setResizable(false);
                choiceStage.show();
            }
        };
    }

}

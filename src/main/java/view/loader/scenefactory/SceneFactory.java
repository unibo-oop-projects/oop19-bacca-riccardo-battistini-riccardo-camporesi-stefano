package view.loader.scenefactory;



import java.io.IOException;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class SceneFactory {


    public final SceneLoader wizardLoader() throws IOException {
        return new SceneLoader() {

            public void load() throws IOException {
                Parent root = FXMLLoader.load(ClassLoader.getSystemResource("layouts/choiceDialog.fxml"));
                Stage choiceStage = new Stage();
                choiceStage.setTitle("Please select those parameters");
                choiceStage.setScene(new Scene(root, choiceStage.getHeight(), choiceStage.getWidth()));
                choiceStage.setResizable(false);
                choiceStage.show();
            }
        };
    }

}










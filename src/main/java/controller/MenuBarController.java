package controller;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import controller.io.ScenarioLoader;
import controller.io.ScenarioLoaderImpl;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuItem;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class MenuBarController {

    /*
     * declarations concerning the choice of the file
     **/
    @FXML
    private Stage primaryStage;

    /*
     * this file contains the path of the recent files
     * */
    private File rec = new File("rec.txt");
    @FXML
    private Menu recent;

    private File configFile;

    private ScenarioLoader scen = new ScenarioLoaderImpl();

    private static final Logger LOGGER = LoggerFactory.getLogger(Logger.ROOT_LOGGER_NAME);

    /**
     * @throws IOException 
     * @sets the configuration file selected by the user
     */
    public void openFile() throws IOException {
        FileChooser fileChooser = new FileChooser();

        /*those extensionFilters allows the user to select only YAML files*/
        FileChooser.ExtensionFilter extFilter = new FileChooser.ExtensionFilter("YAML files (*.yaml)", "*.yaml");
        FileChooser.ExtensionFilter ext2Filter = new FileChooser.ExtensionFilter("YAML files (*.yml)", "*.yml");
        fileChooser.getExtensionFilters().addAll(extFilter, ext2Filter);

        configFile = fileChooser.showOpenDialog(primaryStage);


        if (configFile != null) {
                try {
                    if (scen.load(configFile)) {
                        LOGGER.error("File non riconosciuto !!");
                    }
                    addRecents(configFile);
                    ControllerMediator.getInstance().controlPanelControllerOperateOn();
                } catch (IOException e) {
                    e.printStackTrace();
                }
        }
    }

    /**
     * @return the current configuration file
     */
    public File getCurrentFile() {
        return this.configFile;
    }

    /**
     * @adds the current selected file to the recents menu
     * @param file
     * @throws IOException
     */
    private void addRecents(final File file) throws IOException {

        Files.write(Paths.get(rec.getAbsolutePath()), (file.getAbsolutePath() + "\n").getBytes(), StandardOpenOption.APPEND);
        final MenuItem item = new MenuItem();
        item.setText(file.getName());
        item.setOnAction(event -> {
            System.out.println("apro il file " + item.getText());
            openRecent(file);
        });
        recent.getItems().add(0, item);
    }

    /**
     * @open the selected file
     * @param file
     */
    public void openRecent(final File file) {
        this.configFile = file;
    }

    /**
     * @clears the recent list of files
     */
    @FXML
    public void clear() {
        recent.getItems().clear();
        if (rec.delete()) {
            try {
                rec.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * @exit the simulation
     */
    @FXML
    public void quit() {
        Platform.exit();
        System.exit(0);
    }

    public void goOnce() {
        /*Battistini will implement this method will act on the complete time of the simulation*/
    }

    /**
     * @resets all the parameters about the simulation
     */
    public void resetParameters() {
        //uiController.resetParameters();
    }

    public final void doSomething() {
        //ControllerMediator.getInstance().controlPanelControllerOperateOn();
    }
}

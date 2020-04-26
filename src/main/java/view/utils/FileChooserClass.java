package view.utils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import controller.io.loader.ScenarioLoader;
import controller.io.loader.ScenarioLoaderImpl;
import javafx.scene.control.MenuItem;
import javafx.stage.FileChooser;
import view.controllers.MenuBarController;
import view.mediator.ControllerMediator;

public class FileChooserClass {

    private final MenuBarController controller;

    private ScenarioLoader scen = new ScenarioLoaderImpl();

    private File rec = new File("rec.txt");

    private static final Logger LOGGER = LoggerFactory.getLogger(Logger.ROOT_LOGGER_NAME);

    public FileChooserClass(final MenuBarController controller) {
        this.controller = controller;
    }

    public final void twoLaneSim() throws IOException {
        File twoLane = new File(ClassLoader.getSystemResource("configurations/config.yaml").getFile());
        openFile(twoLane);
    }

    public final void oneLaneSim() throws IOException {
        File oneLane = new File(ClassLoader.getSystemResource("configurations/config.yaml").getFile());
        openFile(oneLane);
    }

    public final void selectNewFile() {
        FileChooser fileChooser = new FileChooser();

        /*those extensionFilters allows the user to select only YAML files*/
        FileChooser.ExtensionFilter extFilter = new FileChooser.ExtensionFilter("YAML files (*.yaml)", "*.yaml");
        fileChooser.getExtensionFilters().addAll(extFilter);

        File configFile = fileChooser.showOpenDialog(controller.getStage());

        openFile(configFile);
    }

    private void addRecents(final File file) throws IOException {

        Files.write(Paths.get(rec.getAbsolutePath()), (file.getAbsolutePath() + "\n").getBytes(), StandardOpenOption.APPEND);
        final MenuItem item = new MenuItem();
        item.setText(file.getName());
        item.setOnAction(event -> {
            System.out.println("apro il file " + item.getText());
            openRecent(file);
        });
        controller.getRecent().getItems().add(0, item);
    }

    private void openFile(final File configFile) {
        if (configFile != null) {
            try {
                if (scen.load(configFile)) {
                    throw new IOException("Unable to recognize file");
                }
              //BasicScenario scenario = new BasicScenario(controller.getParametersInstance);
                addRecents(configFile);
                ControllerMediator.getInstance().controlPanelControllerOperateOn();
            } catch (IOException e) {
                LOGGER.error("Unable to recognize file !!", e);
            }
        }
    }

    public final void openRecent(final File file) {
        openFile(file);
    }

    public final void clearRecents() {
        if (rec.delete()) {
            try {
                rec.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

}

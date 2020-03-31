package controller;

import controller.IO.ConcreteReaderRoutine;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuItem;
import javafx.scene.control.Slider;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

 

/**
 * The Controller related to the layout.fxml GUI.
 * 
 */
public final class UIController {

    private int armed = 0;
    private int simulation = 0;
    /*to do, this value will be taken by the file selected by the user*/
    private int initialValue = 5;
    private ConcreteReaderRoutine reader = new ConcreteReaderRoutine();

    @FXML
    private Slider north;
    @FXML
    private Slider south;
    @FXML
    private Slider east;
    @FXML
    private Slider west;
    @FXML
    private Slider maxAcc;
    @FXML
    private Slider maxDec;
    @FXML
    private Slider greenLight;
    @FXML
    private Slider yellowLight;
    @FXML
    private CheckBox stats;
    @FXML
    private CheckBox dynamicTraffic;
    @FXML
    private CheckBox rain;
    @FXML
    private CheckBox cloudy;
    @FXML
    private CheckBox sun;

    @FXML
    private Stage primaryStage;

    private File rec = new File("rec.txt");
    @FXML
    private Menu recent;

    @FXML
    private VBox controls;

    private File file;


    public void start() {
        conditions();
        if (simulation == 1) {
            System.out.println("hai disattivato la simulazione\n");
            simulation--;
        } else {
            System.out.println("hai attivato la simulazione\n");
            simulation++;
        }
    }

    /*Those methods will set global variables instead of print the number selected"*/
    @FXML
    public void setFromNorth() {
        System.out.println("macchine da nord: " + north.getValue());
    }

    @FXML
    public void setFromSouth() {
        System.out.println("macchine da sud: " + south.getValue());
    }

    @FXML
    public void setFromEast() {
        System.out.println("macchine da est: " + east.getValue());
    }

    @FXML
    public void setFromWest() {
        System.out.println("macchine da ovest: " + west.getValue());
    }

    public void enableStats() {
        if (armed == 1) {
            System.out.println("hai disattivato le statistiche\n");
            armed--;
        } else {
            System.out.println("hai attivato le statistiche\n");
            armed++;
        }
    }

    public void setMaxAcc() {
        System.out.println("max acc: " + maxAcc.getValue());
    }

    public void setMaxDec() {
        System.out.println("max dec: " + maxDec.getValue());
    }

    public void setGreenLight() {
        System.out.println("durata verde: " + greenLight.getValue());
    }

    public void setYellowLight() {
        System.out.println("durata giallo: " + yellowLight.getValue());
    }

    public void resetAll() {
        resetParameters();
        /*also reset time will be added in the future*/
    }

    public void resetParameters() {
        armed = 0;
        stats.setSelected((armed == 0) ? false : true);

        north.setValue(0);
        south.setValue(0);
        east.setValue(0);
        west.setValue(0);
        maxAcc.setValue(0);
        maxDec.setValue(0);
        greenLight.setValue(0);
        yellowLight.setValue(0);
    }

    public void resetTime() {
       simulation = 0;
       /*Battistini will add something to this method because this controls the "clock" of the simulation*/
    }

    public void conditions() {
        rain.setDisable(true);
        sun.setDisable(true);
        cloudy.setDisable(true);
        dynamicTraffic.setDisable(true);
    }

    public void openFile() {
        FileChooser fileChooser = new FileChooser();

        FileChooser.ExtensionFilter extFilter = new FileChooser.ExtensionFilter("TXT files (*.txt)", "*.txt");
        fileChooser.getExtensionFilters().add(extFilter);

        file = fileChooser.showOpenDialog(primaryStage);

        if (file != null) {
            try {
                reader.read(file);
                correctedFile();
                addRecents(file);
       	} 	catch (IOException e1) {
				e1.printStackTrace();
			}
        }
    }

    private void correctedFile() {
        resetAll();
        north.setValue(this.initialValue);
        south.setValue(this.initialValue);
        east.setValue(this.initialValue);
        west.setValue(this.initialValue);
        controls.setDisable(false);
    }

    private void addRecents(final File file) throws IOException {

        Files.write(Paths.get(rec.getAbsolutePath()), (file.getAbsolutePath() + "\n").getBytes(), StandardOpenOption.APPEND);
        final MenuItem item = new MenuItem();
        item.setText(file.getName());
        item.setOnAction(event -> {
            System.out.println("apro il file " + item.getText());
            openRecent(file.getAbsolutePath());
        });
        recent.getItems().add(0, item);
    }

    public void openRecent(final String string) {
        System.out.println("string: " + string);
    }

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

    public void quit() {
        Platform.exit();
        System.exit(0);
    }

    public void goOnce() {
        /*Battistini will implement this method will act on the complete time of the simulation*/
    }

    public File getCurrentFile() {
        return this.file;
    }

}










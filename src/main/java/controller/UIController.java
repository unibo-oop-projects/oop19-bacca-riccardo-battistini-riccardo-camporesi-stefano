package controller;

 

import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Slider;


 

/**
 * The Controller related to the layout.fxml GUI.
 * 
 */
public final class UIController {

    private int armed = 0;
    private int simulation = 0;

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
        armed = 0;
        stats.setSelected((armed == 0) ? false : true);
        simulation = 0;

        north.setValue(0);
        south.setValue(0);
        east.setValue(0);
        west.setValue(0);
        maxAcc.setValue(0);
        maxDec.setValue(0);
        greenLight.setValue(0);
        yellowLight.setValue(0);
    }

    public void conditions() {
        rain.setDisable(true);
        sun.setDisable(true);
        cloudy.setDisable(true);
        dynamicTraffic.setDisable(true);
    }
}
 

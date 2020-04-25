package controller;

import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Slider;
import javafx.scene.layout.VBox;

public class ControlPanelController {

    /**
     * @to know the current state of the stats panel
     * */
    private int setStats = 0;

    private int setDynamicLight = 0;

    /**
     * @to know the current state of the simulation
     * */
    private int simulationStat = 0;


    /*this VBox contains all the controls below*/
    @FXML 
    private VBox controls;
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
    private Slider redLight;
    @FXML
    private CheckBox stats;
    @FXML
    private CheckBox dynamicTrafficLight;


    public final void start() {
        if (simulationStat == 1) {
            System.out.println("hai disattivato la simulazione\n");
            simulationStat--;
        } else {
            System.out.println("hai attivato la simulazione\n");
            simulationStat++;
        }
    }

    /**
     * @sets the values of all the different sliders
     */
    @FXML
    public void setFromNorth() {
        System.out.println("macchine da nord: " + north.getValue());
    }

    @FXML
    public final void setFromSouth() {
        System.out.println("macchine da sud: " + south.getValue());
    }

    @FXML
    public final void setFromEast() {
        System.out.println("macchine da est: " + east.getValue());
    }

    @FXML
    public final void setFromWest() {
        System.out.println("macchine da ovest: " + west.getValue());
    }

    @FXML
    public final void setMaxAcc() {
        System.out.println("max acc: " + maxAcc.getValue());
    }

    @FXML
    public final void setMaxDec() {
        System.out.println("max dec: " + maxDec.getValue());
    }

    @FXML
    public final void setGreenLight() {
        System.out.println("durata verde: " + greenLight.getValue());
    }

    @FXML
    public final void setRedLight() {
        System.out.println("durata rosso: " + redLight.getValue());
    }

    /**
     * @sets activation or reactivation of statistics panel
     */
    public void enableStats() {
        if (setStats == 1) {
            System.out.println("hai disattivato le statistiche\n");
            setStats--;
        } else {
            System.out.println("hai attivato le statistiche\n");
            setStats++;
        }
    }

    /**
     * @sets activation or reactivation of statistics panel
     */
    public void enableDynamicTrafficLight() {
        if (setDynamicLight == 1) {
            System.out.println("hai disattivato il semaforo dinamico\n");
            setDynamicLight--;
        } else {
            System.out.println("hai attivato il semaforo dinamico\n");
            setDynamicLight++;
        }
    }

    /**
     * @resets all the parameters about the simulation
     */
    public void resetParameters() {
        north.setValue(0);
        south.setValue(0);
        east.setValue(0);
        west.setValue(0);
        maxAcc.setValue(0);
        maxDec.setValue(0);
        greenLight.setValue(0);
        redLight.setValue(0);

        setStats = 0;
        stats.setSelected(false);
        setDynamicLight = 0;
        dynamicTrafficLight.setSelected(false);

    }

    public final void resetTime() {
        start();
     }

    /**
     * @resets completely the simulation
     */
    public void resetAll() {
        resetParameters();
        resetTime();
    }

    public final void correctedFile() {
        resetAll();
        controls.setDisable(false);
    }

    public final void operateOn() {
       correctedFile();
    }



}

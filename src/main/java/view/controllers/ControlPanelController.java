package view.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Slider;
import javafx.scene.layout.VBox;
import model.ScenarioParameters;
import view.mediator.ControllerMediator;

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

    private ScenarioParameters parameters = new ScenarioParameters();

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
    private Slider maxVel;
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
        parameters.setCarFromNorth((int) north.getValue());
    }

    @FXML
    public final void setFromSouth() {
        System.out.println("macchine da sud: " + south.getValue());
        parameters.setCarFromSouth((int) south.getValue());
    }

    @FXML
    public final void setFromEast() {
        System.out.println("macchine da est: " + east.getValue());
        parameters.setCarFromEast((int) east.getValue());
    }

    @FXML
    public final void setFromWest() {
        System.out.println("macchine da ovest: " + west.getValue());
        parameters.setCarFromWest((int) west.getValue());
    }

    @FXML
    public final void setMaxVel() {
        System.out.println("max acc: " + maxVel.getValue());
        parameters.setMaxVel((int) maxVel.getValue());
    }

    @FXML
    public final void setGreenLight() {
        System.out.println("durata verde: " + greenLight.getValue());
        parameters.setGreenLightTime((int) greenLight.getValue());
    }

    @FXML
    public final void setRedLight() {
        System.out.println("durata rosso: " + redLight.getValue());
        parameters.setRedLightTime((int) redLight.getValue());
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
            parameters.setEnableDynamicTrafficLight(setDynamicLight);
        } else {
            System.out.println("hai attivato il semaforo dinamico\n");
            setDynamicLight++;
            parameters.setEnableDynamicTrafficLight(setDynamicLight);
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
        maxVel.setValue(3);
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
        controls.setDisable(true);
    }

    public final void correctedFile() {
        resetAll();
        controls.setDisable(false);
    }

    public final void operateOn() {
       correctedFile();
       getParametersInstance();
    }

    public final void getParametersInstance() {
        ControllerMediator.getInstance().menuBarControllerDoSomething(getParameters());
    }

    public final ScenarioParameters getParameters() {
        return this.parameters;
    }


}

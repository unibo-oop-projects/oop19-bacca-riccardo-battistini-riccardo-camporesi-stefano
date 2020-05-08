package view.controllers;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import constraints.Weather;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Slider;
import javafx.scene.layout.VBox;
import utils.Log;
import view.utils.ViewParameters;
import view.loader.scenefactory.SceneManager;
import view.mediator.ControllerMediator;
import view.utils.ControllerVariablesNames;


public class ControlPanelController {

    private ViewParameters viewParam;

    private int simulationStat = 0;
    private int setDynamicLight = 0;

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
    private CheckBox dynamicTrafficLight;

    private Map<ControllerVariablesNames, Double> values = new HashMap<>();

    public final void start() {
        simulationStat = ((simulationStat == 1) ? (0) : (1));
        values.compute(ControllerVariablesNames.SIMULATIONSTAT, (key, val) -> val = (double) simulationStat);
        this.viewParam.setValues(values);
        Log.getConsoleLogger().info("{}", values);
        controls.setDisable(false);
    }


    /**
     * @sets the values of all the different sliders
     */
    @FXML
    public void setFromNorth() {
        values.compute(ControllerVariablesNames.NORTH, (key, val) -> val = north.getValue());

        this.viewParam.setValues(values);
    }

    @FXML
    public final void setFromSouth() {
        values.compute(ControllerVariablesNames.SOUTH, (key, val) -> val = south.getValue());

        this.viewParam.setValues(values);
    }

    @FXML
    public final void setFromEast() {
        values.compute(ControllerVariablesNames.EAST, (key, val) -> val = east.getValue());

        this.viewParam.setValues(values);
    }

    @FXML
    public final void setFromWest() {
        values.compute(ControllerVariablesNames.WEST, (key, val) -> val = west.getValue());

        this.viewParam.setValues(values);
    }

    @FXML
    public final void setMaxVel() {
        values.compute(ControllerVariablesNames.MAXVEL, (key, val) -> val = maxVel.getValue());

        this.viewParam.setValues(values);
    }

    @FXML
    public final void setGreenLight() {
        values.compute(ControllerVariablesNames.GREENLIGHT, (key, val) -> val = greenLight.getValue());

        this.viewParam.setValues(values);
    }

    @FXML
    public final void setRedLight() {
        values.compute(ControllerVariablesNames.REDLIGHT, (key, val) -> val = redLight.getValue());

        this.viewParam.setValues(values);
    }

    /**
     * @sets activation or reactivation of statistics panel
     */
    public void enableDynamicTrafficLight() {
        setDynamicLight = ((setDynamicLight == 1) ? (0) : (1));
        values.compute(ControllerVariablesNames.DYNAMICLIGHT, (key, val) -> val = (double) setDynamicLight);

        this.viewParam.setValues(values);
    }

    /**
     * @resets all the parameters about the simulation
     */
    public void resetParameters() {
        values.entrySet().stream().filter(x -> x.getKey().equals(ControllerVariablesNames.MAXVEL)).map(x -> x.setValue(4.0));
        System.out.println(values);
        north.setValue(0);
        south.setValue(0);
        east.setValue(0);
        west.setValue(0);
        maxVel.setValue(0);
        greenLight.setValue(0);
        redLight.setValue(0);
        dynamicTrafficLight.setSelected(false);

        this.viewParam.setValues(values);
    }

    /**
     * @resets wizard parameters
     */
    private void resetWizard() {
        values.compute(ControllerVariablesNames.NROADS, (key, val) -> val = (double) 0);
        values.compute(ControllerVariablesNames.NLANES, (key, val) -> val = (double) 0);
        values.compute(ControllerVariablesNames.WEATHERCONDITIONS, (key, val) -> val = (double) 0);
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
        resetWizard();
        controls.setDisable(true);
    }

    /**
     * @throws IOException
     * called by menuBarController, create a new scene for the wizard
     */
    public final void operateOn() throws IOException {
        SceneManager manager = new SceneManager();
        manager.getScenefactory().wizardLoader().load();
    }

    public final void confirmWizardParameters(final ChoiceController controller) {
        sliderActivation(controller);
        values.compute(ControllerVariablesNames.NROADS, (key, val) -> val = (double) controller.getNroads());
        values.compute(ControllerVariablesNames.NLANES, (key, val) -> val = (double) controller.getNlanes());
        values.compute(ControllerVariablesNames.WEATHERCONDITIONS, (key, val) -> val = (double) (controller.getWeather() == Weather.SUNNY 
                ? 1 : controller.getWeather() == Weather.CLOUDY 
                ? 2 : 3));
        this.viewParam.setValues(values);
        ControllerMediator.getInstance().createScenarioInstance();
    }

    /**
     * sets slider's activation based on road and lane choices.
     * @param controller
     */
    private void sliderActivation(final ChoiceController controller) {
        if (controller.getNroads().equals(1) && controller.getNlanes().equals(1)) {
            north.setDisable(true);
            south.setDisable(true);
            east.setDisable(true);
        } else if (controller.getNroads().equals(1) && controller.getNlanes().equals(2)) {
            north.setDisable(true);
            south.setDisable(true);
        } else if (controller.getNroads().equals(2) && controller.getNlanes().equals(1)) {
            east.setDisable(true);
            north.setDisable(true);
        } 
    }


    /**
     * @return the controls
     */
    public VBox getControls() {
        return controls;
    }

    /**
     * @return the viewParam
     */
    public ViewParameters getViewParam() {
        return viewParam;
    }


    /**
     * @param viewParam the viewParam to set
     */
    public void setViewParam(final ViewParameters viewParam) {
        this.viewParam = viewParam;
    }


}

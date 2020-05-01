package view.controllers;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Slider;
import javafx.scene.layout.VBox;
import view.utils.ViewParameters;
import view.utils.sceneFactory.SceneManager;
import static model.ModelConstraints.Weather;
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
        System.out.println(values);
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
        north.setValue(0);
        south.setValue(0);
        east.setValue(0);
        west.setValue(0);
        maxVel.setValue(values.get(ControllerVariablesNames.MAXVEL));
        greenLight.setValue(0);
        redLight.setValue(0);
        dynamicTrafficLight.setSelected(false);

        values.entrySet().stream().forEach(x -> x.setValue(0.0));
        values.entrySet().stream().filter(x -> x.getKey().equals(ControllerVariablesNames.MAXVEL)).map(x -> x.setValue(4.0));
        this.viewParam.setValues(values);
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


    public final void operateOn() throws IOException {
        SceneManager manager = new SceneManager();
        manager.getScenefactory().wizardLoader().load();
    }

    public final void confirmWizardParameters(final ChoiceController controller) {
        values.compute(ControllerVariablesNames.NROADS, (key, val) -> val = (double) controller.getNroads());
        values.compute(ControllerVariablesNames.NLANES, (key, val) -> val = (double) controller.getNlanes());
        values.compute(ControllerVariablesNames.WEATHERCONDITIONS, (key, val) -> val = (double) (controller.getWeather() == Weather.SUNNY 
                ? 1 : controller.getWeather() == Weather.CLOUDY 
                ? 2 : 3));
        this.viewParam.setValues(values);
        start();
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

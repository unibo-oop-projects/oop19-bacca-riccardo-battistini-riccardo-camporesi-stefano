package view.controllers;

import java.net.URL;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.Set;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import model.entities.trafficlight.TrafficLight;
import model.entities.vehicle.Vehicle;
import model.environment.cell.Cell;
import model.environment.grid.Grid;
import view.View;
import view.mediator.ControllerMediator;
import view.utils.ControllerVariablesNames;
import view.utils.ViewParameters;

/**
 * The Controller of the main scene. It is connected to a set of subControllers,
 * responsible of handling different areas of the GUI.
 *
 * These are the {@link ControlPanelController}, the {@link SimTabController}
 * and the {@link MenuBarController}.
 *
 * The communication among these classes is possible thanks to the
 * {@link ControllerMediator}.
 *
 * This class has a reference to the view, by which it is observed and to which
 * sends updates whenever a parameter in the GUI is changed.
 */
public class UIController implements Initializable {

    @FXML
    private ControlPanelController settingsController;

    @FXML
    private MenuBarController menuController;

    @FXML
    private SimTabController simTabController;

    private final ViewParameters viewParam = new ViewParameters();
    private View view;

    /**
     * @param location
     * @param resources this method initialize this controller
     */
    @Override
    public void initialize(final URL location, final ResourceBundle resources) {
        this.menuController.setViewParam(this.viewParam);
        this.settingsController.setViewParam(this.viewParam);
        // this.simTabController.setViewParam(viewParam);
        ControllerMediator.getInstance().registerMenuBarController(this.menuController);
        ControllerMediator.getInstance().registerControlPanelController(this.settingsController);
        ControllerMediator.getInstance().registerUIController(this);
    }

    public final void initUIController(final View view) {
        this.view = view;
    }

    /**
     * Tells the main scene that the simulation can begin and allows the user to set
     * parameters. This method is called by
     */
    public final void createScenarioInstance() {
        this.view.loadScenario();
        this.settingsController.getControls().setDisable(false);
    }

    public final void loadBackground(final Grid<Cell> grid) {
        this.simTabController.renderBackground(grid);
    }

    /**
     * @return values instance
     */
    public final Map<ControllerVariablesNames, Double> getUpdate() {
        return this.viewParam.getValues();
    }

    /**
     * Tells the SimTab to render the current status of the simulation, called by
     * View.
     * 
     * @param vehicles
     * @param trafficLights
     */
    public final void render(final Set<Vehicle> vehicles, final Set<TrafficLight> trafficLights) {
        this.simTabController.updateFrame(vehicles, trafficLights);
    }

}

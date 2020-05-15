package view.controllers;

import java.util.Map;
import java.util.Set;

import javafx.fxml.FXML;
import model.entities.trafficlight.PhaseManager;
import model.entities.trafficlight.TrafficLight;
import model.entities.trafficlight.TrafficLight.Phases;
import model.entities.vehicle.Vehicle;
import model.environment.cell.Cell;
import model.environment.grid.Grid;
import view.View;
import view.ViewImpl;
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
public class UIController {

    private ViewParameters viewParam = new ViewParameters();

    @FXML
    private ControlPanelController controlController;

    @FXML
    private MenuBarController menuController;

    @FXML
    private SimTabController simTabController;

    private View view;

    public final void initUIController(final ViewImpl viewImpl) {
        controlController.setViewParam(viewParam);
        simTabController.setViewParam(viewParam);
        ControllerMediator.getInstance().registerMenuBarController(menuController);
        ControllerMediator.getInstance().registerControlPanelController(controlController);
        ControllerMediator.getInstance().registerUIController(this);
        view = viewImpl;
        controlController.resetParameters();
    }

    /**
     * Tells the main scene that the simulation can begin and allows the user to set
     * parameters. This method is called by
     */
    public final void createScenarioInstance() {
        this.view.loadScenario();
        this.controlController.getControls().setDisable(false);
    }

    public final void startSimulation() {
        this.view.startSimulation();
    }

    public final void pauseSimulation() {
        this.view.pauseSimulation();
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

    public final void stopSimulation() {
        this.view.pauseSimulation();
        this.simTabController.resetView();
    }

    public final void updateReport(final Set<Vehicle> vehicles, final PhaseManager<Phases> phMan, final double time) {
        this.simTabController.updateReport(phMan, vehicles, time);
    }

}

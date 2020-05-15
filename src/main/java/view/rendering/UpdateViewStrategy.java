package view.rendering;

import java.util.Set;

import model.entities.trafficlight.PhaseManager;
import model.entities.trafficlight.TrafficLight;
import model.entities.trafficlight.TrafficLight.Phases;
import model.entities.vehicle.Vehicle;
import model.environment.cell.Cell;
import model.environment.grid.Grid;

/**
 * Interface that states how should be displayed entities in the simulation tab.
 */
public interface UpdateViewStrategy {

    /**
     * Creates a background image based on the scenario parameters.
     * 
     * @param cellGrid
     */
    void createBackground(Grid<Cell> cellGrid);

    /**
     * Draws the background on the canvas.
     */
    void renderBackground();

    /**
     * Creates a set of frames with the updated position of each vehicle.
     * 
     * @param vehicles
     * @param trafficLights 
     */
    void composeFrame(Set<Vehicle> vehicles, Set<TrafficLight> trafficLights);

    /**
     * Updates a list of TextField with information related to the TrafficLights of
     * the scenario.
     * 
     * @param phMan
     * @return A string that represent the remaining time before a new phase change
     *         lights
     */
    String updateTrafficLightWidget(PhaseManager<Phases> phMan);

    /**
     * Updates a list of TextField with information related to the Vehicles of the
     * scenario.
     * 
     * @param vehicles
     * @return A string that represent the current number of idle vehicles
     */
    String updateVehiclesWidget(Set<Vehicle> vehicles);

    /**
     * Updates the canvas with the next frame.
     */
    void renderCanvas();

    /**
     * Clears the canvas.
     */
    void clearCanvas();

}

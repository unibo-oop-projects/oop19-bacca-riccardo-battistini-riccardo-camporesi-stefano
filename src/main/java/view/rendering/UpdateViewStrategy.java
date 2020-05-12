package view.rendering;

import java.util.List;
import java.util.Set;

import model.entities.trafficlight.TrafficLight;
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
     * @param trafficLights
     * @return A list of strings that represent the current status of the traffic
     *         lights
     */
    List<String> updateTrafficLightWidget(Set<TrafficLight> trafficLights);

    /**
     * Updates a list of TextField with information related to the Vehicles of the
     * scenario.
     * 
     * @param vehicles
     * @return A list of strings that represent the current status of the vehicles
     */
    List<String> updateVehiclesWidget(Set<Vehicle> vehicles);

    /**
     * Updates the canvas with the next frame.
     */
    void renderCanvas();

    void clearCanvas();
}

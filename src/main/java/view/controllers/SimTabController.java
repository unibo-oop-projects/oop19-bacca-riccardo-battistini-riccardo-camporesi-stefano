package view.controllers;

import view.rendering.UpdateViewStrategy;
import view.rendering.UpdateViewStrategyImpl;
import view.utils.ViewParameters;

import java.util.Set;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.TextField;
import model.entities.trafficlight.TrafficLight;
import model.entities.vehicle.Vehicle;
import model.environment.cell.Cell;
import model.environment.grid.Grid;

public class SimTabController {

    @FXML
    private TextField elapsedTime;

    // private TextField currentIdleVehicles;

    @FXML
    private Canvas canvas;

    private ViewParameters viewParam;

    private UpdateViewStrategy updateStrategy;

    /**
     * @return the viewParam
     */
    public ViewParameters getViewParam() {
        return this.viewParam;
    }

    /**
     * @param viewParam the viewParam to set
     */
    public void setViewParam(final ViewParameters viewParam) {
        this.viewParam = viewParam;
    }

    /**
     * 
     */
    public void resetView() {
        updateStrategy.clearCanvas();
    }

    /**
     *
     * @param vehicles
     * @param trafficLights
     */
    public void updateFrame(final Set<Vehicle> vehicles, final Set<TrafficLight> trafficLights) {
        Platform.runLater(() -> {
            this.updateStrategy.composeFrame(vehicles, trafficLights);
            this.updateStrategy.renderCanvas();
            // List<String> values = updateStrategy.updateTrafficLightWidget(trafficLights);

        });
    }

    /**
     *
     * @param grid
     */
    public void renderBackground(final Grid<Cell> grid) {
        Platform.runLater(() -> {
            this.updateStrategy = new UpdateViewStrategyImpl(this.canvas);
            this.updateStrategy.createBackground(grid);
            this.updateStrategy.renderBackground();
            // this.canvas.setDisable(false);
        });
    }

}

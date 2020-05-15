package view.controllers;

import view.rendering.UpdateViewStrategy;
import view.rendering.UpdateViewStrategyImpl;
import view.utils.ViewParameters;

import java.util.Set;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.TextField;
import model.entities.trafficlight.PhaseManager;
import model.entities.trafficlight.TrafficLight;
import model.entities.trafficlight.TrafficLight.Phases;
import model.entities.vehicle.Vehicle;
import model.environment.cell.Cell;
import model.environment.grid.Grid;

public class SimTabController {

    @FXML
    private TextField elapsedTime;

    @FXML
    private TextField currentIdleVehicles;

    @FXML
    private TextField phaseDuration;

    @FXML
    private Canvas canvas;

    private ViewParameters viewParam;

    private UpdateViewStrategy updateStrategy;

    private int totalTime;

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
        totalTime = 0;
        elapsedTime.setText("0");
        currentIdleVehicles.setText("0");
        phaseDuration.setText("0");
    }

    public final void updateReport(final PhaseManager<Phases> phMan, final Set<Vehicle> vehicles, final double time) {
        this.totalTime += time;
        Platform.runLater(() -> {
            elapsedTime.setText(String.valueOf(totalTime));
            currentIdleVehicles.setText(this.updateStrategy.updateVehiclesWidget(vehicles));
            phaseDuration.setText(this.updateStrategy.updateTrafficLightWidget(phMan));
        });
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
        });
    }

    /**
     *
     * @param grid
     */
    public void renderBackground(final Grid<Cell> grid) {
        Platform.runLater(() -> {
            this.updateStrategy = new UpdateViewStrategyImpl(this.canvas, grid);
            this.updateStrategy.createBackground(grid);
            this.updateStrategy.renderBackground();
        });
    }

}

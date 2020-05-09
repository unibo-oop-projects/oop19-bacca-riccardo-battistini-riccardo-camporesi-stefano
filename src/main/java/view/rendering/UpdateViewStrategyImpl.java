package view.rendering;

import static constraints.GridConstraints.GRID_HEIGHT;
import static constraints.GridConstraints.GRID_WIDTH;

import java.util.List;
import java.util.Set;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.image.PixelWriter;
import javafx.scene.image.WritableImage;
import javafx.scene.paint.Color;
import model.entities.trafficlight.TrafficLight;
import model.entities.vehicle.Vehicle;
import model.environment.Point;
import model.environment.cell.Cell;
import model.environment.grid.Grid;
import view.utils.images.ImageManager;
import view.utils.images.Tiles;

public class UpdateViewStrategyImpl implements UpdateViewStrategy {

    private static final Logger LOGGER = LoggerFactory.getLogger(UpdateViewStrategyImpl.class);
    private static final ImageManager IMAGE_MANAGER = ImageManager.getImageLoaderInstance();

    private final int canvasWidth;
    private final int canvasHeight;
    private final int cellWidth;
    private final int cellHeight;

    private final WritableImage backgroundImage;
    private final boolean imageBuilt;
    private final GraphicsContext gc;
    private Image frame;

    /**
     * Canvas width and height can assume only fixed values based on the resolution
     * chosen.
     *
     * @param canvas
     */
    public UpdateViewStrategyImpl(final Canvas canvas) {
        this.gc = canvas.getGraphicsContext2D();
        this.canvasWidth = (int) canvas.getWidth();
        this.canvasHeight = (int) canvas.getHeight();
        this.backgroundImage = new WritableImage(this.canvasWidth, this.canvasHeight);
        this.imageBuilt = false;
        this.cellWidth = this.canvasWidth / GRID_WIDTH;
        this.cellHeight = this.canvasHeight / GRID_HEIGHT;
    }

    /**
     * Creates a procedural generated image from a {@link Grid}.
     */
    @Override
    public void createBackground(final Grid<Cell> cellGrid) {
        final PixelWriter writer = this.backgroundImage.getPixelWriter();
        this.drawEnvironment(Color.GREEN);
        this.drawRoads(writer, cellGrid);
    }

    private void drawEnvironment(final Color color) {
        this.gc.setFill(color);
    }

    private void drawRoads(final PixelWriter writer, final Grid<Cell> cellGrid) {
        cellGrid.getKeyStream().forEach(t -> {
            writer.setPixels(t.getX() * this.cellWidth, t.getY() * this.cellHeight, this.cellWidth, this.cellHeight,
                    IMAGE_MANAGER.getTileReader(Tiles.ROAD), 0, 0);
        });
    }

    /**
     * Draws the procedural generated image on the canvas, only if it has been
     * previously created.
     *
     * @throws IllegalStateException if the image is not yet created.
     */
    @Override
    public void renderBackground() {
        if (!this.imageBuilt) {
            LOGGER.error("A background image must be created first", new IllegalStateException());
        }
        this.gc.drawImage(this.backgroundImage, 0, 0);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void renderCanvas() {
        this.gc.drawImage(this.frame, 0, 0);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void composeFrame(final Set<Vehicle> vehicles) {
        final WritableImage frame = new WritableImage(this.canvasWidth, this.canvasHeight);
        final PixelWriter writer = frame.getPixelWriter();
        vehicles.forEach(v -> this.drawVehicle(writer, v.getPosition()));
        this.frame = frame;
    }

    /**
     * @param writer
     * @param point
     */
    private void drawVehicle(final PixelWriter writer, final Point point) {
        // TODO i veicoli non vanno disegnati così.
        this.gc.setFill(Color.DARKGREEN);
        this.gc.fillRect(point.getX() * this.cellWidth, point.getY() * this.cellHeight, this.canvasWidth,
                this.cellHeight);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<String> updateVehiclesWidget(final Set<Vehicle> vehicles) {
        return null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<String> updateTrafficLightWidget(final Set<TrafficLight> trafficLights) {
        return null;
    }

}

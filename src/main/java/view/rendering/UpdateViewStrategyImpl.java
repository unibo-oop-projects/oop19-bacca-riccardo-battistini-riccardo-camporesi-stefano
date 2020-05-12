package view.rendering;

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
import view.utils.ColorUtils;
import view.utils.images.ImageManager;
import view.utils.images.Tiles;

public class UpdateViewStrategyImpl implements UpdateViewStrategy {

    private static final Logger LOGGER = LoggerFactory.getLogger(UpdateViewStrategyImpl.class);
    private static final ImageManager IMAGE_MANAGER = ImageManager.getImageLoaderInstance();
    private static final int DRAWING_DIM = 78;
    private static final int CANVAS_DIM = 1248;
    private static final int ZOOMED_IMAGE = 320;

    private final int canvasWidth;
    private final int canvasHeight;
    private final int cellWidth;
    private final int cellHeight;

    private final WritableImage backgroundImage;
    private boolean imageBuilt;
    private final GraphicsContext gc;
    private WritableImage zoom = new WritableImage(CANVAS_DIM / 2, CANVAS_DIM / 2);
    private WritableImage zoomFrame = new WritableImage(CANVAS_DIM / 2, CANVAS_DIM / 2);

    /**
     * Canvas width and height can assume only fixed values based on the resolution
     * chosen.
     *
     * @param canvas
     */
    public UpdateViewStrategyImpl(final Canvas canvas) {
        this.gc = canvas.getGraphicsContext2D();
        this.canvasWidth = /*(int) canvas.getWidth();*/ CANVAS_DIM;
        this.canvasHeight = /*(int) canvas.getHeight();*/ CANVAS_DIM;
        this.backgroundImage = new WritableImage(CANVAS_DIM, CANVAS_DIM);
        this.imageBuilt = false;
        this.cellWidth = this.canvasWidth / DRAWING_DIM;
        this.cellHeight = this.canvasHeight / DRAWING_DIM;
    }

    /**
     * Creates a procedural generated image from a {@link Grid}.
     */
    @Override
    public void createBackground(final Grid<Cell> cellGrid) {
        final PixelWriter writer = this.backgroundImage.getPixelWriter();
        this.drawEnvironment(Color.GREEN);
        this.drawRoads(writer, cellGrid);
        this.imageBuilt = true;
    }

    private void drawEnvironment(final Color color) {
        this.gc.setFill(color);
        this.gc.fillRect(0, 0, this.canvasWidth, this.canvasHeight);
    }

    private void drawRoads(final PixelWriter writer, final Grid<Cell> cellGrid) {
        cellGrid.getKeyStream().forEach(t -> {
            writer.setPixels(t.getX() * this.cellWidth, t.getY() * this.cellHeight, this.cellWidth, this.cellHeight,
                    IMAGE_MANAGER.getTileReader(Tiles.ROAD), 0, 0);
        });
        zoom.getPixelWriter().setPixels(0, 0, CANVAS_DIM / 2, CANVAS_DIM / 2, backgroundImage.getPixelReader(), ZOOMED_IMAGE, ZOOMED_IMAGE);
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
        this.gc.drawImage(this.zoom, 0, 0);
    }

    /**
     * 
     */
    @Override
    public void clearCanvas() {
        gc.clearRect(0, 0, 624, 624);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void renderCanvas() {
        this.gc.drawImage(this.zoom, 0, 0);
        this.gc.drawImage(this.zoomFrame, 0, 0);
    }

    /**
     * {@inheritDoc}
     * @return 
     */
    @Override
    public void composeFrame(final Set<Vehicle> vehicles, final Set<TrafficLight> trafficLights) {
        final WritableImage frame = new WritableImage(this.canvasWidth, this.canvasHeight);
        final PixelWriter writer = frame.getPixelWriter();
        vehicles.forEach(v -> this.drawVehicle(writer, v.getPosition()));
        //this.frame = frame;
        this.zoomFrame.getPixelWriter().setPixels(0, 0, CANVAS_DIM / 2, CANVAS_DIM / 2, frame.getPixelReader(), ZOOMED_IMAGE, ZOOMED_IMAGE);
    }

    /**
     * @param writer
     * @param point
     */
    private void drawVehicle(final PixelWriter writer, final Point point) {
        // TODO i veicoli non vanno disegnati così.
        //this.gc.setFill(Color.ALICEBLUE);
        LOGGER.info("Point: {}", point);
        LOGGER.info("x: {}", point.getX() * this.cellWidth);
        LOGGER.info("y: {}", point.getY() * this.cellHeight);
        writer.setPixels(point.getX() * cellWidth,
                point.getY() * cellHeight, cellWidth, cellHeight, ColorUtils.randomColoredTile(cellWidth, cellHeight).getPixelReader(), 0, 0);
        //this.gc.fillRect(point.getX() * this.cellWidth, point.getY() * this.cellHeight, 16, 16);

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

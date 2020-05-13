package view.rendering;

import java.util.List;
import java.util.Set;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import constraints.DirOfMovement;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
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
import constraints.VehicleConstraints.Status;

public class UpdateViewStrategyImpl implements UpdateViewStrategy {

    private static final Logger LOGGER = LoggerFactory.getLogger(UpdateViewStrategyImpl.class);
    private static final ImageManager IMAGE_MANAGER = ImageManager.getImageLoaderInstance();
    private static final int DRAWING_DIM = 78;
    private static final int CANVAS_DIM = 1248;
    private static final int ZOOMED_IMAGE = 320;
    private static final int OFFSET = 3;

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
        vehicles.forEach(v -> this.drawVehicle(writer, v));

        for (TrafficLight t : trafficLights) {
            drawTrafficLight(writer, t);
        }
        this.zoomFrame.getPixelWriter().setPixels(0, 0, CANVAS_DIM / 2, CANVAS_DIM / 2,
                frame.getPixelReader(), ZOOMED_IMAGE, ZOOMED_IMAGE);
    }

    /**
     * @param writer
     * @param point
     */
    private void drawVehicle(final PixelWriter writer, final Vehicle vehicle) {
        writer.setPixels(vehicle.getPosition().getX() * cellWidth,
                vehicle.getPosition().getY() * cellHeight, cellWidth, cellHeight, ((vehicle.getStatus().equals(Status.IDLE)) 
                        ? ColorUtils.sequentialColoredTile(ColorUtils.VEHICLE_COLOURS, cellWidth, cellHeight).getPixelReader() 
                                : ColorUtils.coloredTile(Color.RED, cellWidth, cellHeight).getPixelReader()), 0, 0);

    }

    private void drawTrafficLight(final PixelWriter writer, final TrafficLight trafficLight) {
        int offsetX = computeOffset(trafficLight.getSense()).getX();
        int offsetY = computeOffset(trafficLight.getSense()).getY();
        Point point = trafficLight.getPosition();
        //LOGGER.info("pos: {}", point);
        //LOGGER.info("offsetX: {}", (point.getX() + offsetX) * cellWidth);
        //LOGGER.info("offsetY: {}", (point.getY() + offsetY) * cellWidth);
        writer.setPixels((point.getX() + offsetX) * cellWidth,
                (point.getY() + offsetY) * cellHeight, cellWidth, cellHeight, 
                ColorUtils.coloredTile(ColorUtils.mapPhaseToColor(trafficLight.getCurrentPhase()), cellWidth, cellHeight).getPixelReader(), 0, 0);
    }

    private Point computeOffset(final DirOfMovement dirOfMovement) {
        Point offset;
        switch (dirOfMovement) {
        case NORTH_SOUTH:
            offset = Point.of(-OFFSET, OFFSET);
            break;
        case SOUTH_NORTH:
            offset = Point.of(OFFSET, -OFFSET);
            break;
        case EAST_WEST:
            offset = Point.of(OFFSET, OFFSET);
            break;
        case WEST_EAST:
            offset = Point.of(-OFFSET, -OFFSET);
            break;
            default:
                throw new IllegalArgumentException("No valid direction of movement was selected");
        }
        return offset;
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

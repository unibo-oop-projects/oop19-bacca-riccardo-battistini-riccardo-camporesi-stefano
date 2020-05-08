package view.rendering;

import static constraints.GridConstraints.GRID_HEIGHT;
import static constraints.GridConstraints.GRID_WIDTH;
import static view.utils.ViewConstraints.CELL_HEIGHT;
import static view.utils.ViewConstraints.CELL_WIDTH;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.PixelWriter;
import javafx.scene.image.WritableImage;
import model.environment.cell.Cell;
import model.environment.grid.Grid;
import utils.Log;
import view.utils.Mapper;

public class SimulationViewStrategyImpl implements SimulationViewStrategy {

    private static final int PREFERRED_CANVAS_HEIGHT = GRID_HEIGHT * CELL_HEIGHT;
    private static final int PREFERRED_CANVAS_WIDTH = GRID_WIDTH * CELL_WIDTH;

    private final Grid<Cell> cellGrid;
    private WritableImage customImage;
    private boolean imageBuilt;
    private GraphicsContext gc;

    public SimulationViewStrategyImpl(final Grid<Cell> cellGrid, final GraphicsContext gc) {
        this.cellGrid = cellGrid;
        this.customImage = new WritableImage(PREFERRED_CANVAS_WIDTH, PREFERRED_CANVAS_HEIGHT);
        this.imageBuilt = false;
        this.gc = gc;
    }


    /**
     * Creates a procedural generated image from a {@link Grid}.
     */
    @Override
    public void createBackground() {
        PixelWriter writer = customImage.getPixelWriter();
        cellGrid.getKeyStream()
                .forEach(t -> {
                    if (Mapper.getTileReader(t, cellGrid).isEmpty()) {
                        Log.getConsoleLogger().error("No pixelReader associated to the cell was found",
                                new IllegalStateException());
                    }
                    writer.setPixels(t.getX() * CELL_WIDTH, t.getY() * CELL_HEIGHT, CELL_WIDTH,
                            CELL_HEIGHT, Mapper.getTileReader(t, cellGrid).get(), 0, 0);
                });
    }

    /**
     * Draws the procedural generated image on the canvas, only if it has been previously created.
     * @throws IllegalStateException if the image is not yet created.
     */
    @Override
    public void renderBackground() {
        if (!imageBuilt) {
            Log.getConsoleLogger().error("A background image must be created first",
                    new IllegalStateException());
        }
        gc.drawImage(customImage, 0, 0);
    }

    @Override
    public void composeFrame() {
        // TODO Auto-generated method stub
        
    }

    @Override
    public void renderCanvas() {
        // TODO Auto-generated method stub
        
    }

}

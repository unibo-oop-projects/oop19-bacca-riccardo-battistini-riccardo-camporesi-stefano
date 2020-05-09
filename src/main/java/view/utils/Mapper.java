package view.utils;

import java.util.Optional;
import java.util.stream.IntStream;

import javafx.scene.image.PixelReader;
import model.environment.Point;
import model.environment.cell.Cell;
import model.environment.cell.Cell.Type;
import model.environment.grid.Grid;
import view.utils.images.ImageManager;
import view.utils.images.Tiles;

import static constraints.GridConstraints.GRID_HEIGHT;
import static constraints.GridConstraints.GRID_WIDTH;

/**
 * Utility class that allows to associate to properties of entities of the model 
 * properties related to their visual representation.
 */
public final class Mapper {

    private static final ImageManager IMAGE_MANAGER = ImageManager.getImageLoaderInstance();

    private Mapper() { }

    /**
     * Associates to each {@link Cell} a {@link PixelReader} of the tile to draw on the canvas.
     * @param cellPosition The {@link Point} in which is the cell to check
     * @param grid The {@link Grid} in which the cell is located
     * @return An optional which contains a {@link PixelReader} to allow writing the Tile on a custom {@link WritableImage}
     * or nothing if no tile associated to the type is found.
     */
    public static Optional<PixelReader> getTileReader(final Point cellPosition, final Grid<Cell> grid) {

        if (grid.getElement(cellPosition).getType().equals(Type.SIMPLE)) {

            return Optional.of(checkNeighbourhoodConnection(cellPosition, grid));

        } else if (grid.getElement(cellPosition).getType().equals(Type.CONNECTION)
                || grid.getElement(cellPosition).getType().equals(Type.CROSSROAD)
                || grid.getElement(cellPosition).getType().equals(Type.START)
                || grid.getElement(cellPosition).getType().equals(Type.END)) {

            return Optional.of(IMAGE_MANAGER.getTileReader(Tiles.ROAD));
        } else {
            return Optional.empty();
        }
    }

    private static PixelReader checkNeighbourhoodConnection(final Point cellPosition, final Grid<Cell> grid) {

       boolean isBorderRoad = IntStream.range(cellPosition.getY() - 1, cellPosition.getY() + 1)
                .boxed()
                .flatMap(y -> IntStream.range(cellPosition.getY() - 1, cellPosition.getX() + 1).boxed().map(x -> Point.of(x, y)))
                .filter(x -> x.getX() >= 0 && x.getY() >= 0)
                .filter(x -> x.getX() <= GRID_WIDTH && x.getY() <= GRID_HEIGHT)
                .map(p -> grid.getElement(p).getType())
                .anyMatch(p -> p.equals(Type.CONNECTION));

       if (isBorderRoad) {
           return IMAGE_MANAGER.getTileReader(Tiles.ROAD_BORDER);
       } else {
           return IMAGE_MANAGER.getTileReader(Tiles.GRASS);
       }
    }

}

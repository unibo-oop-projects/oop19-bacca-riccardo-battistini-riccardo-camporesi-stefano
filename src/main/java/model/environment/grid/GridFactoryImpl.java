package model.environment.grid;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import model.environment.Point;
import model.environment.cell.Cell;
import model.environment.cell.Cell.Type;
import model.environment.cell.CellImpl;

/**
 * 
 */
public final class GridFactoryImpl implements GridFactory {

    /**
     * @return new grid composed by cells
     * @param rows
     * @param cols
     */
    public Grid<Cell> createCellGrid(final int rows, final int cols) {
        Grid<Cell> grid = new GridImpl<Cell>(rows, cols);
        Set<Point> positions = new HashSet<>();
        positions = IntStream.range(0, rows)
                        .boxed()
                        .flatMap(r -> IntStream.range(0, cols).boxed().map(c -> Point.of(r, c)))
                        .collect(Collectors.toSet());

        for (Point pos: positions) {
            grid.getGenericMap().put(pos, new CellImpl(Type.SIMPLE, pos));
        }
        return grid;
    }

    /**
     * @return new Grid composed by cellView
     * @param rows
     * @param cols
     * 
     */
    public Grid<CellView> createCellViewGrid(final int rows, final int cols) {
        Grid<CellView> grid = new GridImpl<CellView>(rows, cols);
        Set<Point> positions = new HashSet<>();
        positions = IntStream.range(0, rows)
                        .boxed()
                        .flatMap(r -> IntStream.range(0, cols).boxed().map(c -> Point.of(r, c)))
                        .collect(Collectors.toSet());

        for (Point pos: positions) {
            grid.getGenericMap().put(pos, new CellView(pos));
        }
        return grid;
    }

}

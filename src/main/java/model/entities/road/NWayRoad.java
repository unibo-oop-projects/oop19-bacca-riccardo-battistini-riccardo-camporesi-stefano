package model.entities.road;

import model.environment.cell.Cell;
import model.environment.grid.Grid;

/**
 *
 */
public abstract class NWayRoad implements Road {
    private final Grid<Cell> grid;

    /**
     *
     * @param grid
     */
    public NWayRoad(final Grid<Cell> grid) {
        this.grid = grid;
    }

    /**
     *
     * @return the central row of the grid
     */
    public int distanceRow() {
        int dist;
        dist = (int) Math.ceil((double) this.grid.getNumberRows() / (2));
        return dist;
    }

    /**
     *
     * @return the central column of the grid
     */
    public int distanceCol() {
        int dist;
        dist = (int) Math.ceil((double) this.grid.getNumberColumns() / (2));
        return dist;
    }

}

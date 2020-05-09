package model.entities.road;

import java.util.LinkedList;
import java.util.List;

import constraints.DirOfMovement;
import controller.data.RoadData;
import model.environment.Point;
import model.environment.cell.Cell;
import model.environment.grid.Grid;

/**
 *
 */
public class OneWayRoad extends NWayRoad {

    private final RoadData info;
    private final List<Point> startPoint;
    private final List<Point> endPoint;
    private final Grid<Cell> grid;

    /**
     *
     * @param sd1
     * @param grid
     */
    public OneWayRoad(final RoadData sd1, final Grid<Cell> grid) {
        super(grid, sd1);
        this.info = sd1;
        this.grid = grid;
        this.startPoint = new LinkedList<>();
        this.endPoint = new LinkedList<>();
    }

    /**
     *
     * @param sense: the sense of the lane
     */
    @Override
    List<Point> findStart(final DirOfMovement sense) {

        switch (sense) {

        case WEST_EAST:
            this.startPoint.add(Point.of(0, this.distanceRow()));
            break;

        case EAST_WEST:
            this.startPoint.add(Point.of(this.grid.getNumberColumns() - 1, this.distanceRow()));
            break;

        case NORTH_SOUTH:
            this.startPoint.add(Point.of(this.distanceCol(), this.grid.getNumberRows() - 1));
            break;

        case SOUTH_NORTH:
            this.startPoint.add(Point.of(this.distanceCol(), 0));

        default:
            break;
        }
        return this.startPoint;
    }

    /**
     * @param sense: the sense of the lane
     */
    @Override
    List<Point> findEnd(final DirOfMovement sense) {

        switch (sense) {

        case WEST_EAST:
            this.endPoint.add(Point.of(this.grid.getNumberColumns() - 1, this.distanceRow()));
            break;

        case EAST_WEST:
            this.endPoint.add(Point.of(0, this.distanceRow()));
            break;

        case NORTH_SOUTH:
            this.endPoint.add(Point.of(this.distanceCol(), 0));
            break;

        case SOUTH_NORTH:
            this.endPoint.add(Point.of(this.distanceCol(), this.grid.getNumberRows() - 1));

        default:
            break;
        }
        return this.endPoint;
    }
}

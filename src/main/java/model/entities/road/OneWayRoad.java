package model.entities.road;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.IntStream;

import constraints.DirOfMovement;
import controller.data.RoadData;
import model.entities.lane.Lane;
import model.entities.lane.LaneImpl;
import model.environment.Point;
import model.environment.cell.Cell;
import model.environment.cell.CellImpl;
import model.environment.cell.Cell.Type;
import model.environment.grid.Grid;

/**
 * 
 */
public class OneWayRoad extends NWayRoad  {

    private RoadData info;
    private List<Point> startPoint;
    private List<Point> endPoint;
    private Grid<Cell> grid;
  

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

        case WEST_EAST : this.startPoint.add(Point.of(0, this.distanceRow()));
        break;

        case EAST_WEST : this.startPoint.add(Point.of(grid.getNumberColumns() - 1, this.distanceRow())); 
        break;

        case NORTH_SOUTH : this.startPoint.add(Point.of(this.distanceCol(), grid.getNumberRows() - 1));
        break;

        case SOUTH_NORTH : this.startPoint.add(Point.of(this.distanceCol(), 0));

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

            case WEST_EAST : this.endPoint.add(Point.of(grid.getNumberColumns() - 1, this.distanceRow()));
            break;

            case EAST_WEST : this.endPoint.add(Point.of(0, this.distanceRow())); 
            break;
 
            case NORTH_SOUTH : this.endPoint.add(Point.of(this.distanceCol(), 0));
            break;

            case SOUTH_NORTH : this.endPoint.add(Point.of(this.distanceCol(), grid.getNumberRows() - 1));

            default:
            break;
        }
        return this.endPoint;
    }
}

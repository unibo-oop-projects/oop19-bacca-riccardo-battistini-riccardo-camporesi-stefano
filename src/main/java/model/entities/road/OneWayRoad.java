package model.entities.road;

import java.util.LinkedList;
import java.util.List;

import constraints.DirOfMovement;
import controller.data.RoadData;
import model.environment.Point;
import model.environment.cell.Cell;
import model.environment.cell.CellImpl;
import constraints.CellConstraints;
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

    }

    /**
     * Method to create a road with 1 lane.
     */
    public void createRoad() {
        Set<Lane> lanes = new HashSet<>();

        this.findStart(info.getSense());
        this.findEnd(info.getSense());
        this.setCell();
        Lane lane = new LaneImpl(startPoint, endPoint, grid);
        lanes.add(lane);
        this.road.put(info.getName(), lanes);

    }

    /**
     * set all cells that need to create the lane.
     */
    private void setCell() {

        if (info.getSense().equals(DirOfMovement.EAST_WEST) || info.getSense().equals(DirOfMovement.WEST_EAST)) {
            grid.setRow(startPoint.getY(), new CellImpl(CellConstraints.SIMPLE));
            IntStream.range(0, grid.getNumberColumns()).boxed().forEach(x -> {
               grid.getElement(Point.of(x, startPoint.getY())).setPosition(Point.of(x, startPoint.getY()));
            });
        }
        else {
            grid.setColumn(startPoint.getX(), new CellImpl(CellConstraints.SIMPLE));
            IntStream.range(0, grid.getNumberRows()).boxed().forEach(y -> {
                grid.getElement(Point.of(startPoint.getX(), y)).setPosition(Point.of(startPoint.getX(), y));
             });
        }
        return this.endPoint;
    }
}

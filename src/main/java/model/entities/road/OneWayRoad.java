package model.entities.road;

import java.util.HashMap;
import java.util.HashSet;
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
public class OneWayRoad extends NWayRoad {

    private final RoadData info;
    private Point startPoint;
    private Point endPoint;
    private final Grid<Cell> grid;
    private final Map<String, Set<Lane>> road;

    /**
     *
     * @param sd1
     * @param grid
     */
    public OneWayRoad(final RoadData sd1, final Grid<Cell> grid) {
        super(grid);
        this.info = sd1;
        this.grid = grid;
        this.road = new HashMap<>();
    }

    /**
     *
     * @param sense: the sense of the lane
     */
    private void findStart(final DirOfMovement sense) {

        switch (sense) {

        case WEST_EAST:
            this.startPoint = Point.of(0, this.distanceRow());
            break;

        case EAST_WEST:
            this.startPoint = Point.of(this.grid.getNumberColumns() - 1, this.distanceRow());
            break;

        case NORTH_SOUTH:
            this.startPoint = Point.of(this.distanceCol(), this.grid.getNumberRows() - 1);
            break;

        case SOUTH_NORTH:
            this.startPoint = Point.of(this.distanceCol(), 0);

        default:
            this.startPoint = null;
            break;
        }
    }

    /**
     * @param sense: the sense of the lane
     */
    private void findEnd(final DirOfMovement sense) {

        switch (sense) {

        case WEST_EAST:
            this.endPoint = Point.of(this.grid.getNumberColumns() - 1, this.distanceRow());
            break;

        case EAST_WEST:
            this.endPoint = Point.of(0, this.distanceRow());
            break;

        case NORTH_SOUTH:
            this.endPoint = Point.of(this.distanceCol(), 0);
            break;

        case SOUTH_NORTH:
            this.endPoint = Point.of(this.distanceCol(), this.grid.getNumberRows() - 1);

        default:
            this.endPoint = null;
            break;
        }

    }

    /**
     * Method to create a road with 1 lane.
     */
    @Override
    public void createRoad() {
        final Set<Lane> lanes = new HashSet<>();

        this.findStart(this.info.getSense());
        this.findEnd(this.info.getSense());
        this.setCell();
        final Lane lane = new LaneImpl(this.startPoint, this.endPoint, this.grid);
        lanes.add(lane);
        this.road.put(this.info.getName(), lanes);

    }

    /**
     * set all cells that need to create the lane.
     */
    private void setCell() {

        if (this.info.getSense().equals(DirOfMovement.EAST_WEST) || this.info.getSense().equals(DirOfMovement.WEST_EAST)) {
            this.grid.setRow(this.startPoint.getY(), new CellImpl(Type.SIMPLE));
            IntStream.range(0, this.grid.getNumberColumns()).boxed().forEach(x -> {
                this.grid.getElement(Point.of(x, this.startPoint.getY())).setPosition(Point.of(x, this.startPoint.getY()));
            });
        } else {
            this.grid.setColumn(this.startPoint.getX(), new CellImpl(Type.SIMPLE));
            IntStream.range(0, this.grid.getNumberRows()).boxed().forEach(y -> {
                this.grid.getElement(Point.of(this.startPoint.getX(), y)).setPosition(Point.of(this.startPoint.getX(), y));
            });
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Map<String, Set<Lane>> getRoads() {
        return this.road;
    }

}

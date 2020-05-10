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
import constraints.CellConstraints;
import model.environment.grid.Grid;

/**
 * 
 */
public class OneWayRoad extends NWayRoad  {

    private RoadData info;
    private Point startPoint;
    private Point endPoint;
    private Grid<Cell> grid;
    private Map<String, Set<Lane>> road;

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

        case WEST_EAST : this.startPoint = Point.of(0, this.distanceRow());
        break;

        case EAST_WEST : this.startPoint = Point.of(grid.getNumberColumns() - 1, this.distanceRow()); 
        break;

        case NORTH_SOUTH : this.startPoint = Point.of(this.distanceCol(), grid.getNumberRows() - 1);
        break;

        case SOUTH_NORTH : this.startPoint = Point.of(this.distanceCol(), 0);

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

            case WEST_EAST : this.endPoint = Point.of(grid.getNumberColumns() - 1, this.distanceRow());
            break;
    
            case EAST_WEST : this.endPoint = Point.of(0, this.distanceRow()); 
            break;
 
            case NORTH_SOUTH : this.endPoint = Point.of(this.distanceCol(), 0);
            break;

            case SOUTH_NORTH : this.endPoint = Point.of(this.distanceCol(), grid.getNumberRows() - 1);

            default:
                this.endPoint = null;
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
    }

    /**
    *  {@inheritDoc}
    */
    @Override
    public Map<String, Set<Lane>> getRoads() {
        return this.road;
    }

}

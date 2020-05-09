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
public abstract class NWayRoad implements Road {
    private Grid<Cell> grid;
    private RoadData info;
    private List<Point> startPoint;
    private List<Point> endPoint;
    private Map<String, Set<Lane>> road;

    /**
     *
     * @param grid
     */
    public NWayRoad(final Grid<Cell> grid, final RoadData sd1) {
      this.grid = grid;
      this.info = sd1;
      this.startPoint = new LinkedList<>();
      this.endPoint = new LinkedList<>();
      this.road = new HashMap<>();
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

    /**
     * set all cells that need to create the lane.
     */
    public void setCell(final List<Point> startPoints, final RoadData info) {
        for (Point i : startPoints) {
            if (info.getSense().equals(DirOfMovement.EAST_WEST) || info.getSense().equals(DirOfMovement.WEST_EAST)) {
                grid.setRow(i.getY(), new CellImpl(Type.SIMPLE));
                IntStream.range(0, grid.getNumberColumns()).boxed().forEach(x -> {
                   grid.getElement(Point.of(x, i.getY())).setPosition(Point.of(x, i.getY()));
                });
            }
            else {
                grid.setColumn(i.getX(), new CellImpl(Type.SIMPLE));
                IntStream.range(0, grid.getNumberRows()).boxed().forEach(y -> {
                    grid.getElement(Point.of(i.getX(), y)).setPosition(Point.of(i.getX(), y));
                 });
            }
         }
    }

    /**
     * Method to create a road with 1 lane.
     */
    public void createRoad() {
        Set<Lane> lanes = new HashSet<>();

        this.startPoint = this.findStart(info.getSense());
        this.endPoint = this.findEnd(info.getSense());
        this.setCell(startPoint, info);
        for (int l = 0; l < info.getLanesNumber(); l++) {

            lanes.add(new LaneImpl(startPoint.get(l), endPoint.get(l), grid));
        }
        this.road.put(info.getName(), lanes);

    }

    /**
     *  {@inheritDoc}
     */
     @Override
     public Map<String, Set<Lane>> getRoads() {
         return this.road;
     }

    abstract List<Point> findStart(final DirOfMovement sense );

    abstract List<Point> findEnd(final DirOfMovement sense);
}

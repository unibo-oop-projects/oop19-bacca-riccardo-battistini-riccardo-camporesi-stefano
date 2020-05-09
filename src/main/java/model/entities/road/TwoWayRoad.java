package model.entities.road;

import model.entities.lane.Lane;
import model.entities.lane.LaneImpl;
import model.environment.Point;
import model.environment.cell.Cell;
import model.environment.cell.Cell.Type;
import model.environment.cell.CellImpl;
import model.environment.grid.Grid;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.IntStream;

import constraints.DirOfMovement;
import controller.data.RoadData;

/**
 *
 */
public class TwoWayRoad extends NWayRoad {

    private final RoadData info;
    private final List<Point> startPoints;
    private final List<Point> endPoints;
    private final Grid<Cell> grid;
    private final Map<String, Set<Lane>> road;

    /**
     *
     * @param info
     * @param grid
     */
    public TwoWayRoad(final RoadData info, final Grid<Cell> grid) {
        super(grid);
        this.info = info;
        this.grid = grid;
        this.startPoints = new LinkedList<>();
        this.endPoints = new LinkedList<>();
        this.road = new HashMap<>();
    }

    /**
     * trovo i punti di inizio delle lane relativa e una road , è la n-esima strada
     * (o orizzontale o verticale).
     */
    private void findStart(final DirOfMovement sense) {

        if (sense.equals(DirOfMovement.WEST_EAST) || sense.equals(DirOfMovement.EAST_WEST)) {
            this.startPoints.add(Point.of(0, this.distanceRow()));
            this.startPoints.add(Point.of(this.grid.getNumberColumns() - 1, this.distanceRow() + 1));
        } else {
            this.startPoints.add(Point.of(this.distanceCol(), this.grid.getNumberRows() - 1));
            this.startPoints.add(Point.of(this.distanceCol() + 1, 0));

        }
    }

    private void findEnd(final DirOfMovement sense) {

        if (sense.equals(DirOfMovement.EAST_WEST) || sense.equals(DirOfMovement.WEST_EAST)) {
            this.endPoints.add(Point.of(this.grid.getNumberColumns() - 1, this.distanceRow()));
            this.endPoints.add(Point.of(0, this.distanceRow() + 1));
        } else {
            this.endPoints.add(Point.of(this.distanceCol(), 0));
            this.endPoints.add(Point.of(this.distanceCol() + 1, this.grid.getNumberRows() - 1));
        }

    }

    /**
     *
     * create a road with 2 lane.
     */
    @Override
    public void createRoad() {
        final Set<Lane> lanes = new HashSet<>();

        this.findStart(this.info.getSense());
        this.findEnd(this.info.getSense());
        this.setCell();
        final Lane lane1 = new LaneImpl(this.startPoints.get(0), this.endPoints.get(0), this.grid);
        final Lane lane2 = new LaneImpl(this.startPoints.get(1), this.endPoints.get(1), this.grid);
        lanes.add(lane1);
        lanes.add(lane2);

        this.road.put(this.info.getName(), lanes);
    }

    /**
     * set all cells that need to create the lane.
     */
    private void setCell() {
        for (final Point i : this.startPoints) {
            if (this.info.getSense().equals(DirOfMovement.EAST_WEST) || this.info.getSense().equals(DirOfMovement.WEST_EAST)) {
                this.grid.setRow(i.getY(), new CellImpl(Type.SIMPLE));
                IntStream.range(0, this.grid.getNumberColumns()).boxed().forEach(x -> {
                    this.grid.getElement(Point.of(x, i.getY())).setPosition(Point.of(x, i.getY()));
                });
            } else {
                this.grid.setColumn(i.getX(), new CellImpl(Type.SIMPLE));
                IntStream.range(0, this.grid.getNumberRows()).boxed().forEach(y -> {
                    this.grid.getElement(Point.of(i.getX(), y)).setPosition(Point.of(i.getX(), y));
                });
            }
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

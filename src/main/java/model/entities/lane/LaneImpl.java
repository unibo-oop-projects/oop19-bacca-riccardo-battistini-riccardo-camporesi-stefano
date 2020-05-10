package model.entities.lane;

import java.util.stream.Stream;

import org.jgrapht.graph.DefaultWeightedEdge;
import org.jgrapht.graph.SimpleDirectedWeightedGraph;

import constraints.DirOfMovement;
import model.environment.Point;
import model.environment.cell.Cell;
import constraints.CellConstraints;
import model.environment.grid.Grid;

/**
 * questa classe impiega un'interfaccia fluente, significa che ogni metodo
 * restituisce un'istanza della stesa classe che si sta cercando di modificare,
 * posso fare modifica parziali ad alcuni campi.
 */
public class LaneImpl implements Lane {

    private static final int WEIGHT = 1;
    private final Point start;
    private final Point end;
    private DirOfMovement sense;
    private final Grid<Cell> grid;
    private final SimpleDirectedWeightedGraph<Cell, DefaultWeightedEdge> lane;

    /**
     *
     * @param start
     * @param end
     * @param grid
     */
    public LaneImpl(final Point start, final Point end, final Grid<Cell> grid) {
        this.start = start;
        this.end = end;
        this.grid = grid;
        this.lane = new SimpleDirectedWeightedGraph<>(DefaultWeightedEdge.class);
        this.findSense();
        this.createLane();
    }

    /**
     *
     * @return the sense of the lane.
     */
    private void findSense() {

        if (this.start.getX() == this.end.getX()) {
            this.sense = this.start.getY() < this.end.getY() ? DirOfMovement.SOUTH_NORTH : DirOfMovement.NORTH_SOUTH;
        }
        if (this.start.getY() == this.end.getY()) {
            this.sense = this.start.getX() < this.end.getX() ? DirOfMovement.WEST_EAST : DirOfMovement.EAST_WEST;
        }

    }

    /**
     * @return a lane where cell start type and end type are set.
     */
    private Lane setStartEnd() {

        this.grid.getElement(this.start).setType(CellConstraints.START);
        this.grid.getElement(this.end).setType(CellConstraints.END);
        return this;
    }

    /**
     * @return lane where the type cell of the graph are set.
     */
    private Lane setConnectCrossroad() {

        this.refinedSet().filter(p -> p != this.start).filter(p -> p != this.end).map(p -> this.grid.getElement(p))
                .forEach(p -> p.setType(p.getType() == CellConstraints.CONNECTION ? CellConstraints.CROSSROAD : CellConstraints.CONNECTION));
        return this;
    }

    /**
     * @return the cell that need to be set.
     */
    private Stream<Point> refinedSet() {

        if (this.sense.equals(DirOfMovement.EAST_WEST) || this.sense.equals(DirOfMovement.WEST_EAST)) {

            return this.grid.getKeyStream().filter(p -> p.getY() == this.start.getY());
        } else {

            return this.grid.getKeyStream().filter(p -> p.getX() == this.start.getX());
        }
    }

    /**
     * @return the parameters needed to create the graph.
     */
    private Point setParameters() {

        int x;
        int y;

        if (this.sense.equals(DirOfMovement.EAST_WEST) || this.sense.equals(DirOfMovement.WEST_EAST)) {
            x = this.start.getX();
            y = this.end.getX();
        } else {
            x = this.start.getY();
            y = this.end.getY();
        }
        return Point.of(x, y);
    }

    /**
     * create vertices of the graph.
     */
    private void createVertices() {
        final Point p = this.setParameters();

        for (int i = p.getX(); i <= p.getY(); i++) {
            if (this.sense.equals(DirOfMovement.WEST_EAST)) {
                this.lane.addVertex(this.grid.getElement(Point.of(i, this.end.getY())));
            }
            if (this.sense.equals(DirOfMovement.SOUTH_NORTH)) {
                this.lane.addVertex(this.grid.getElement(Point.of(this.end.getX(), i)));
            }
        }

        for (int i = p.getX(); i >= p.getY(); i--) {
            if (this.sense.equals(DirOfMovement.EAST_WEST)) {
                this.lane.addVertex(this.grid.getElement(Point.of(i, this.end.getY())));
            }
            if (this.sense.equals(DirOfMovement.NORTH_SOUTH)) {
                this.lane.addVertex(this.grid.getElement(Point.of(this.end.getX(), i)));
            }
        }
    }

    /**
     * create edges of the graph.
     */
    private void createEdges() {
        final Point p = this.setParameters();

        for (int i = p.getX(); i < p.getY(); i++) {
            if (this.sense.equals(DirOfMovement.WEST_EAST)) {

                final DefaultWeightedEdge d = new DefaultWeightedEdge();
                this.lane.addEdge(this.grid.getElement(Point.of(i, this.end.getY())),
                        this.grid.getElement(Point.of(i + 1, this.end.getY())), d);
                this.lane.setEdgeWeight(d, WEIGHT);
            }
            if (this.sense.equals(DirOfMovement.SOUTH_NORTH)) {

                final DefaultWeightedEdge d = new DefaultWeightedEdge();
                this.lane.addEdge(this.grid.getElement(Point.of(this.end.getX(), i)),
                        this.grid.getElement(Point.of(this.end.getX(), i + 1)), d);
                this.lane.setEdgeWeight(d, WEIGHT);
            }
        }

        for (int i = p.getX(); i > p.getY(); i--) {
            if (this.sense.equals(DirOfMovement.EAST_WEST)) {

                final DefaultWeightedEdge d = new DefaultWeightedEdge();
                this.lane.addEdge(this.grid.getElement(Point.of(i, this.end.getY())),
                        this.grid.getElement(Point.of(i - 1, this.end.getY())), d);
                this.lane.setEdgeWeight(d, WEIGHT);
            }
            if (this.sense.equals(DirOfMovement.NORTH_SOUTH)) {

                final DefaultWeightedEdge d = new DefaultWeightedEdge();
                this.lane.addEdge(this.grid.getElement(Point.of(this.end.getX(), i)),
                        this.grid.getElement(Point.of(this.end.getX(), i - 1)), d);
                this.lane.setEdgeWeight(d, WEIGHT);
            }
        }
    }

    /**
     * create the lane.
     */
    private void createLane() {
        this.setConnectCrossroad();
        this.setStartEnd();
        this.createVertices();
        this.createEdges();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public DirOfMovement getSense() {
        return this.sense;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public SimpleDirectedWeightedGraph<Cell, DefaultWeightedEdge> getLane() {
        return this.lane;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Point getStart() {
        return this.start;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Point getEnd() {
        return this.end;
    }


}

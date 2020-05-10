package model.entities.road;

import model.entities.lane.Lane;
import model.entities.lane.LaneImpl;
import model.environment.Point;
import model.environment.cell.Cell;
import constraints.CellConstraints;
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

        private RoadData info;
        private List<Point> startPoints;
        private List<Point> endPoints;
        private Grid<Cell> grid;
        

    /**
     * 
     * @param info
     * @param grid
     */
    public TwoWayRoad(final RoadData info, final Grid<Cell> grid) {
        super(grid, info);
        this.info = info;
        this.grid = grid;
        this.startPoints = new LinkedList<>();
        this.endPoints = new LinkedList<>();
        
    }

   /**
    * trovo i punti di inizio delle lane relativa e una road , è la n-esima strada (o orizzontale o verticale).
    */
    List<Point> findStart(final DirOfMovement sense) {

        if (sense.equals(DirOfMovement.WEST_EAST) || sense.equals(DirOfMovement.EAST_WEST)) {
            this.startPoints.add(Point.of(0, this.distanceRow()));
            this.startPoints.add(Point.of(grid.getNumberColumns() - 1, this.distanceRow() + 1));
        }
        else {
            this.startPoints.add(Point.of(this.distanceCol(), grid.getNumberRows() - 1));
            this.startPoints.add(Point.of(this.distanceCol() + 1, 0));

        }
        return this.startPoints;
    }

     List<Point> findEnd(final DirOfMovement sense) {

        if (sense.equals(DirOfMovement.EAST_WEST) || sense.equals(DirOfMovement.WEST_EAST)) {
            this.endPoints.add(Point.of(grid.getNumberColumns() - 1, this.distanceRow()));
            this.endPoints.add(Point.of(0, this.distanceRow() + 1));
        }
        else {
            this.endPoints.add(Point.of(this.distanceCol(), 0));
            this.endPoints.add(Point.of(this.distanceCol() + 1, grid.getNumberRows() - 1));
        }
        return this.endPoints;
    }

    /**
     * 
     * create a road with 2 lane.
     */
     public void createRoad() {
          Set<Lane> lanes = new HashSet<>();

          this.findStart(info.getSense());
          this.findEnd(info.getSense());
          this.setCell();
          Lane lane1 = new LaneImpl(startPoints.get(0), endPoints.get(0), this.grid);
          Lane lane2 = new LaneImpl(startPoints.get(1), endPoints.get(1), this.grid);
          lanes.add(lane1);
          lanes.add(lane2);

          this.road.put(info.getName(), lanes);
    }

     /**
      * set all cells that need to create the lane.
      */
     private void setCell() {
         for (Point i : startPoints) {
             if (info.getSense().equals(DirOfMovement.EAST_WEST) || info.getSense().equals(DirOfMovement.WEST_EAST)) {
                 grid.setRow(i.getY(), new CellImpl(CellConstraints.SIMPLE));
                 IntStream.range(0, grid.getNumberColumns()).boxed().forEach(x -> {
                    grid.getElement(Point.of(x, i.getY())).setPosition(Point.of(x, i.getY()));
                 });
             }
             else {
                 grid.setColumn(i.getX(), new CellImpl(CellConstraints.SIMPLE));
                 IntStream.range(0, grid.getNumberRows()).boxed().forEach(y -> {
                     grid.getElement(Point.of(i.getX(), y)).setPosition(Point.of(i.getX(), y));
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

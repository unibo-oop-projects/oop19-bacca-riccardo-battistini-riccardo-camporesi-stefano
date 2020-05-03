package model.entities.road;

import model.ModelConstraints.DirOfMovement;
import model.environment.cell.Cell;
import model.environment.grid.Grid;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang3.tuple.Pair;

import controller.io.data.RoadInfo;


public class TwoWayRoad extends NWayRoad {

    private RoadInfo info;
    private List<Pair<Integer, Integer>> startPoint;
    private List<Pair<Integer, Integer>> endPoint;
    private Grid<Cell> grid;
    private Map<String, Set<Lane>> road;



    public TwoWayRoad(final RoadInfo info, final Grid<Cell> grid) {
        super(grid);
        this.info = info;
        this.grid = grid;
        this.startPoint = new LinkedList<>();
        this.endPoint = new LinkedList<>();
        this.road = new HashMap<>();
    }

   /**
    * trovo i punti di inizio delle lane relativa e una road , è la n-esima strada (o orizzontale o verticale).
    */
    private void findStart(final DirOfMovement sense) {

        if (sense.equals(DirOfMovement.WEST_EAST) || sense.equals(DirOfMovement.EAST_WEST)) {
              this.startPoint.add(Pair.of(0, this.distanceRow()));
              this.startPoint.add(Pair.of(grid.getnColumns() - 1, this.distanceRow() + 1));
        }
        else {
              this.startPoint.add(Pair.of(this.distanceCol(), grid.getnRows() - 1));
              this.startPoint.add(Pair.of(this.distanceCol() + 1, 0));

        }
    }

    private void findEnd(final DirOfMovement sense) {

       if (sense.equals(DirOfMovement.EAST_WEST) || sense.equals(DirOfMovement.WEST_EAST)) {
            this.endPoint.add(Pair.of(grid.getnColumns() - 1, this.distanceRow()));
            this.endPoint.add(Pair.of(0, this.distanceRow() + 1));
      }
       else {
            this.endPoint.add(Pair.of(this.distanceCol(), 0));
            this.endPoint.add(Pair.of(this.distanceCol() + 1, grid.getnRows() - 1));
       }
    }

    /**
     * 
     * create a road with 2 lane.
     */
     public void createRoad() {
          Set<Lane> lanes = new HashSet<>();

          this.findStart(info.getSense());
          this.findEnd(info.getSense());

          Lane lane1 = new LaneImpl(startPoint.get(0), endPoint.get(0), this.grid);
          Lane lane2 = new LaneImpl(startPoint.get(1), endPoint.get(1), this.grid);

          lanes.add(lane1);
          lanes.add(lane2);

          this.road.put(info.getName(), lanes);
    }

    /**
     * {@inheritDoc}
     */
     @Override
     public Map<String, Set<Lane>> getRoads() {

         return this.road;
     }

}

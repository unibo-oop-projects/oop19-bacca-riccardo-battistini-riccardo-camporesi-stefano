package model.entities.road;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang3.tuple.Pair;

import controller.io.data.RoadInfo;
import model.ModelConstraints.DirOfMovement;
import model.environment.cell.Cell;
import model.environment.grid.Grid;

public class OneWayRoad extends NWayRoad  {

    private RoadInfo info;
    private Pair<Integer, Integer> startPoint;
    private Pair<Integer, Integer> endPoint;
    private Grid<Cell> grid;
    private Map<String, Set<Lane>> road;


    public OneWayRoad(final RoadInfo sd1, final Grid<Cell> grid) {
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

              case WEST_EAST : this.startPoint = Pair.of(0, this.distanceRow());
               break;

              case EAST_WEST : this.startPoint = Pair.of(grid.getnColumns() - 1, this.distanceRow()); 
               break;

              case NORTH_SOUTH : this.startPoint = Pair.of(this.distanceCol(), grid.getnRows() - 1);
               break;

              case SOUTH_NORTH : this.startPoint = Pair.of(this.distanceCol(), 0);

              default:
                 this.startPoint = null;
               break;
              }
   }

    /**
     * 
     * @param sense: the sense of the lane 
     */
    private void findEnd(final DirOfMovement sense) {

              switch (sense) {

              case WEST_EAST : this.endPoint = Pair.of(grid.getnColumns() - 1, this.distanceRow());
               break;

              case EAST_WEST : this.endPoint = Pair.of(0, this.distanceRow()); 
               break;

              case NORTH_SOUTH : this.endPoint = Pair.of(0, this.distanceCol());
               break;

              case SOUTH_NORTH : this.endPoint = Pair.of(grid.getnRows() - 1, this.distanceCol());

              default:
                  this.endPoint = null;
               break;
               }

      }

      /**
       * 
       * roads create road with 1 lane.
       */
      public void createRoad() {
          Set<Lane> lanes = new HashSet<>();

          this.findStart(info.getSense());
          this.findEnd(info.getSense());

          Lane lane = new LaneImpl(startPoint, endPoint, grid);

          lanes.add(lane);
          this.road.put(info.getName(), lanes);

      }

    /**
    *  {@inheritDoc}
    */
    @Override
    public Map<String, Set<Lane>> getRoads() {

        return this.road;
    }

}

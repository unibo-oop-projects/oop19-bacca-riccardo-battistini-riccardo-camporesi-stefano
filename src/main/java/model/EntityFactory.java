package model;

import static model.ModelConstraints.AREAOFCONTROL;
import static model.ModelConstraints.GRIDHEIGTH;
import static model.ModelConstraints.GRIDWIDTH;
import static model.ModelConstraints.MINACCELERATION;
import static model.ModelConstraints.MINVELOCITY;

import java.util.HashSet;
import java.util.Map.Entry;
import java.util.Set;

import org.jgrapht.Graphs;
import org.jgrapht.graph.DefaultWeightedEdge;
import org.jgrapht.graph.SimpleDirectedWeightedGraph;

import controller.io.data.RoadInfo;
import controller.io.data.ScenarioData;
import controller.io.data.VehicleInfo;
import model.environment.cell.Cell;
import model.environment.grid.Grid;
import model.environment.grid.GridImpl;
import model.ModelConstraints.DirOfMovement;
import model.entities.road.Lane;
import model.entities.road.OneWayRoad;
import model.entities.road.Road;
import model.entities.road.TwoWayRoad;
import model.entities.vehicle.Vehicle;
import model.entities.vehicle.VehicleBuilder;

/**
 * This class's purpose is to create the entities necessary for the creation of a BasicScenario.
 */
public class EntityFactory {
    
    /**
     * @return a vehicleBuilder, vehicles without a departure point and a destination point
     */
    private VehicleBuilder createPlainVehicles() {
        VehicleBuilder vehicleBuilder = new VehicleBuilder()
                .setVelocity(MINVELOCITY + 1)
                .setAcceleration(MINACCELERATION)
                .setAreaOfControl(AREAOFCONTROL);
        return vehicleBuilder;
    }

    /**
     * @param vehicles - vehicles passed to this function are missing the departure
     *                 and destination Pair.
     * @return a Set of VehicleInfo which are now complete of departure point
     *         (Pair(x,y)) and destination point (Pair(x,y)).
     */
    public Set<Vehicle> createVehicles(final VehicleInfo vehicles) {
        Set<Vehicle> completeVehicles;
        
        for (int i = 0; i < vehicles.getNumber(); i++) { 
            completeVehicles.add(createPlainVehicles()
                    .setDeparture(x, y)
                    .setDestination(x, y)
                    .build());
        }
        return completeVehicles;

    }

    /**
     * 
     * @param sd1 info of the roads
     * @return set of roads
     */
    public Set<Road> createRoads(final ScenarioData sd1) {
      Grid<Cell> grid = new GridImpl<>(GRIDWIDTH, GRIDHEIGTH);
      Set<Road> roads = new HashSet<>();
      for (RoadInfo road : sd1.getRoads()) {
         switch (road.getLanesNumber()) {

         case 1 : Road r1 = new OneWayRoad(road, grid);
                  r1.createRoad(); 
                  roads.add(r1);
         break;

         case 2 : Road r2 = new TwoWayRoad(road, grid);
                  r2.createRoad();
                  roads.add(r2);
         break;

        default:
            break;
         }
      }
      return roads;
    }

    /**
     * 
     * @param roads a set of all roads 
     * @return merge all lanes in one graphs
     */
    public SimpleDirectedWeightedGraph<Cell, DefaultWeightedEdge> createGraph(final Set<Road> roads) {
        SimpleDirectedWeightedGraph<Cell, DefaultWeightedEdge> lanes = new SimpleDirectedWeightedGraph<Cell, DefaultWeightedEdge>(DefaultWeightedEdge.class);

        roads.stream().flatMap(i -> i.getRoads().entrySet().stream())
                      .flatMap(j -> j.getValue().stream())
                      .forEach(k -> Graphs.addGraph(lanes, k.getLane()));

        return lanes;
    }
}

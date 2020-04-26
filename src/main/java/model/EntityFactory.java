package model;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

import org.apache.commons.lang3.tuple.Pair;
import org.jgrapht.Graphs;
import org.jgrapht.graph.DefaultWeightedEdge;
import org.jgrapht.graph.SimpleDirectedWeightedGraph;

import static controller.io.ModelConstraints.MINVELOCITY;
import static controller.io.ModelConstraints.AREAOFCONTROL;
import static controller.io.ModelConstraints.GRIDHEIGTH;
import static controller.io.ModelConstraints.GRIDWIDTH;
import static controller.io.ModelConstraints.DirOfMovement;
import model.entities.Vehicle;
import model.entities.VehicleBuilder;
import model.Grid.Grid;
import model.Grid.GridImpl;
import model.entities.OneWayRoad;
import model.entities.Road;
import model.entities.TwoWayRoad;

/**
 * This class's purpose is to create the entities necessary for the creation of a BasicScenario.
 */
public class EntityFactory {
    private Map<List<Vehicle>, List<Pair<Integer, Integer>>> carRoutes = new HashMap<>();
    private Grid<Cell> grid;
    private boolean checkGrid;
    private boolean checkRoads;
    private boolean checkGraph;
    private boolean checkVehicles;

    public void check() {
        this.checkGrid = false;
        this.checkRoads = false;
        this.checkGraph = false;
        this.checkVehicles = false;
    }

   /**
    * 
    * @return create grid
    */
    public Grid<Cell> createGrid() {
        
        this.grid = new GridImpl<Cell>(GRIDWIDTH, GRIDHEIGTH);
        this.checkGrid = true;

        return this.grid;

    }


    /**
     * 
     * @param allRoads info of the roads
     * @return set of roads
     */
    public Set<Road> createRoads(final Set<RoadInfo> allRoads) {
         Set<Road> roads = new HashSet<>();

         if (this.checkGrid) {
 
              for (RoadInfo road : allRoads) {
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
              this.checkRoads = true;
         }
         else {
             throw new IllegalStateException("Grid has not yet been created!");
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

        if (this.checkRoads) {

            roads.stream().flatMap(i -> i.getRoads().entrySet().stream())
                          .flatMap(j -> j.getValue().stream())
                          .forEach(k -> Graphs.addGraph(lanes, k.getLane()));

            this.checkGraph = true;
        }
        else {
            throw new IllegalStateException("Roads have not yet been created!");
        }

        return lanes;
    }

    /**
     * @return a vehicleBuilder, vehicles without a departure point and a destination point
     */
    private VehicleBuilder createPlainVehicles() {

      VehicleBuilder vehicleBuilder = new VehicleBuilder()
                    .setVelocity(MINVELOCITY + 1)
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
        
        if (this.checkGraph) {
            for (int i = 0; i < vehicles.getNumber(); i++) { 
                completeVehicles.add(createPlainVehicles()
                        .setDeparture(x, y)
                        .setDestination(x, y)
                        .build());
            }
        }
        else {
            throw new IllegalStateException("Lanes haven't yet been merged!");
        }
        return completeVehicles;

    }

    /*
     * this method set the route that every car has to do from start to finisch (departure and destination into a map with pair, with
     * shortest path algorithm of JgraphT)
     */
    public void setRoute(Vehicle vehicle) {     
        for(Entry<List<Vehicle>, List<Pair<Integer, Integer>>> entry: carRoutes.entrySet()) {
            if(entry.getValue().get(entry.getValue().size()-1).equals(vehicle.getDestination()) && entry.getValue().get(0).equals(vehicle.getDeparture())) {
                entry.getKey().add(vehicle);
            }
            else {
                List<Vehicle> list = new LinkedList<>();
                list.add(vehicle);
                //entry.put(list, //metodo che calcola il percorso con le pair avendo pair di partenza e di desstinazione)
            }
        }
    }

    private Pair<Integer, Integer> setDeparturePoint(DirOfMovement sense) {
  
        switch(sense) {
        
        case WEST_EAST: 
        }
    }
}

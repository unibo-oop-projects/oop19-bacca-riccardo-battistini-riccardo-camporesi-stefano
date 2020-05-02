package model;

import static model.ModelConstraints.AREAOFCONTROL;
import static model.ModelConstraints.MINVELOCITY;


import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.Queue;
import java.util.Random;

import org.apache.commons.lang3.tuple.Pair;
import org.jgrapht.Graphs;
import org.jgrapht.alg.DijkstraShortestPath;
import org.jgrapht.graph.DefaultWeightedEdge;
import org.jgrapht.graph.SimpleDirectedWeightedGraph;

import controller.io.data.RoadInfo;
import controller.io.data.VehicleInfo;
import model.entities.road.OneWayRoad;
import model.entities.road.Road;
import model.entities.road.TwoWayRoad;
import model.entities.vehicle.Vehicle;
import model.entities.vehicle.VehicleBuilder;
import model.environment.cell.Cell;
import model.environment.grid.Grid;
import model.environment.grid.GridFactory;
import model.environment.grid.GridFactoryImpl;

/**
 * This class's purpose is to create the entities necessary for the creation of a BasicScenario.
 */
public class EntityFactory {
    private boolean checkGrid;
    private boolean checkRoads;
    private boolean checkGraph;
    private boolean checkVehicles;
    private boolean checkTrafficLight;

    /**
     * this fields are used to verify that the creation is done in the right order.
     */
    public void check() {
        this.checkGrid = false;
        this.checkRoads = false;
        this.checkGraph = false;
        this.checkVehicles = false;
        this.checkTrafficLight = false;
    }

   /**
    * 
    * @param gridWidth the width of the grid
    * @param gridHeight the height of the grid
    * @return the grid
    */
    public Grid<Cell> createGrid(final int gridWidth, final int gridHeight) {
        GridFactory factory = new GridFactoryImpl();
        this.checkGrid = true;
        return factory.createCellGrid(gridWidth, gridHeight);
    }

    /**
     * 
     * @param allRoads all the info of the roads
     * @param grid grid where road are created
     * @return create all the Roads
     */
    public Set<Road> createRoads(final Set<RoadInfo> allRoads, final Grid<Cell> grid) {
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
         } else {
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
        } else {
            throw new IllegalStateException("Roads have not yet been created!");
        }

        return lanes;
    }

   /**
    * 
    * @param vehicles all the info of the vehicles
    * @param roads all roads built
    * @return create all vehicles
    */
    public Set<Vehicle> createVehicles(final Set<VehicleInfo> vehicles, final Set<Road> roads) {
         Set<Vehicle> totalVehicles = new HashSet<>();
         List<Pair<Integer, Integer>> endPoints = this.findEnd(roads);
         Pair<Integer, Integer> start;
         Random r = new Random();

        if (this.checkGraph) {
            for (VehicleInfo v : vehicles) {
              start = this.findStart(v, roads);
              totalVehicles.addAll(this.createSetVehicles(v, start, endPoints.get(r.nextInt(endPoints.size()))));
            }
            this.checkVehicles = true;
        } else {
           throw new IllegalStateException("Lanes haven't yet been merged!");
        }
       return totalVehicles;
    }

    /**
     * 
     * @param vehicles info of a group of vehicles
     * @param roads all roads built
     * @return a set of vehicle built
     */
    private Set<Vehicle> createSetVehicles(final VehicleInfo vehicles, final Pair<Integer, Integer> start, final Pair<Integer, Integer> end) {
        Set<Vehicle> vehiclesSet = new HashSet<>();
        Pair<Integer, Integer> departure = start;
        Pair<Integer, Integer> destination = end;

       for (int i = 0; i < vehicles.getNumber(); i++) { 
           vehiclesSet.add(new VehicleBuilder()
                      .setVelocity(MINVELOCITY + 1)
                      .setAreaOfControl(AREAOFCONTROL)
                      .setDeparture(departure.getLeft(), departure.getRight())
                      .setDestination(destination.getLeft(), destination.getRight())
                      .build());
            }
        return vehiclesSet;
    }

    /**
     * 
     * @param vehicle that have been created the Path
     * @param carPath Map where there's a list of the Vehicle that have the same Path
     * @param mergedLane the final Graph Lane
     * @param grid
     */
    public void setVehiclesPath(final Vehicle vehicle, final Map<Set<Vehicle>, LinkedList<Pair<Integer, Integer>>> carPath, final SimpleDirectedWeightedGraph<Cell, DefaultWeightedEdge> mergedLane, final Grid<Cell> grid) {
        Set<Vehicle> list = new HashSet<>();
        LinkedList<Pair<Integer, Integer>> vehiclePath = new LinkedList<>();
        List<DefaultWeightedEdge> edges;

        if (this.checkVehicles) {
            for (Entry<Set<Vehicle>, LinkedList<Pair<Integer, Integer>>> entry: carPath.entrySet()) {
                if (entry.getValue().getFirst().equals(vehicle.getDeparture()) && entry.getValue().getLast().equals(vehicle.getDestination())) {

                    entry.getKey().add(vehicle);
                } else {
                     edges = DijkstraShortestPath.findPathBetween(mergedLane, grid.getElement(vehicle.getDeparture()), grid.getElement(vehicle.getDestination()));
                     edges.stream().forEach(edge -> vehiclePath.add(mergedLane.getEdgeSource(edge).getPosition()));
                     vehiclePath.add(vehicle.getDestination());
                     list.add(vehicle);
                     carPath.put(list, vehiclePath);
                }
            }
       } else {
            throw new IllegalStateException("Vehicles haven't been created!");
        }
    }



    /**
     * 
     * @param roads
     * @return
     */
    private List<Pair<Integer, Integer>> findEnd(final Set<Road> roads) {

        List<Pair<Integer, Integer>> endPoints = new LinkedList<>();

        roads.stream().flatMap(i -> i.getRoads().entrySet().stream())
                      .flatMap(j -> j.getValue().stream())
                      .forEach(k -> endPoints.add(k.getEnd()));

        return endPoints;
    }

    /**
     * 
     * @param vehicles
     * @param roads
     * @return
     */

    private Pair<Integer, Integer> findStart(final VehicleInfo vehicles, final Set<Road> roads) {
       Queue<Pair<Integer, Integer>> startPoint = new LinkedList<>();
       roads.stream().flatMap(i -> i.getRoads().entrySet().stream())
                     .flatMap(j -> j.getValue().stream())
                     .filter(k -> k.getSense().equals(vehicles.getSense()))
                     .forEach(l -> startPoint.add(l.getStart()));
 
      return startPoint.poll();
    }
}

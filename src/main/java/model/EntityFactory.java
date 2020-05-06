package model;

import static constraints.VehicleConstraints.AREA_OF_CONTROL;
import static constraints.VehicleConstraints.MIN_VELOCITY;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.Queue;
import java.util.Random;

import org.jgrapht.Graphs;
import org.jgrapht.alg.DijkstraShortestPath;
import org.jgrapht.graph.DefaultWeightedEdge;
import org.jgrapht.graph.SimpleDirectedWeightedGraph;

import constraints.DirOfMovement;
import controller.data.RoadData;
import controller.data.VehicleData;
import model.entities.road.OneWayRoad;
import model.entities.road.Road;
import model.entities.road.TwoWayRoad;
import model.entities.trafficlight.TrafficLight;
import model.entities.trafficlight.TrafficLightImpl;
import model.entities.vehicle.Vehicle;
import model.entities.vehicle.VehicleBuilder;
import model.environment.Point;
import model.environment.cell.Cell;
import model.environment.cell.Cell.Type;
import model.environment.grid.Grid;
import model.environment.grid.GridFactory;
import model.environment.grid.GridFactoryImpl;
import utils.Log;

/**
 * This class's purpose is to create the entities necessary for the creation of a BasicScenario.
 */
public class EntityFactory {
    private boolean checkGrid;
    private boolean checkRoads;
    private boolean checkGraph;
    private boolean checkVehicles;

    /**
     * this fields are used to verify that the creation is done in the right order.
     */
    public void check() {
        this.checkGrid = false;
        this.checkRoads = false;
        this.checkGraph = false;
        this.checkVehicles = false;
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
    public Set<Road> createRoads(final Set<RoadData> allRoads, final Grid<Cell> grid) {
         Set<Road> roads = new HashSet<>();

         if (this.checkGrid) {
 
              for (RoadData road : allRoads) {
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
            Log.getConsoleLogger().error("Roads have not yet been created!", new IllegalStateException());
        }

        return lanes;
    }

   /**
    * 
    * @param vehicles all the info of the vehicles
    * @param roads all roads built
    * @return create all vehicles
    */
    public Set<Vehicle> createVehicles(final Set<VehicleData> vehicles, final Set<Road> roads) {
         Set<Vehicle> totalVehicles = new HashSet<>();
         List<Point> endPoints = this.findEnd(roads);
         Point start;
         Random r = new Random();

        if (this.checkGraph) {
            for (VehicleData v : vehicles) {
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
    private Set<Vehicle> createSetVehicles(final VehicleData vehicles, final Point start, final Point end) {
        Set<Vehicle> vehiclesSet = new HashSet<>();
        Point departure = start;
        Point destination = end;

       for (int i = 0; i < vehicles.getNumber(); i++) { 
           vehiclesSet.add(new VehicleBuilder()
                      .setVelocity(MIN_VELOCITY + 1)
                      .setAreaOfControl(AREA_OF_CONTROL)
                      .setSense(vehicles.getSense())
                      .setDeparture(departure.getX(), departure.getY())
                      .setDestination(destination.getX(), destination.getY())
                      .build());
            }
        return vehiclesSet;
    }

    /**
     * 
     * @param mergedLane the final Graph Lane
     * @param grid
     * @param vehicles
     * @return carPth
     */
    public Map<Set<Vehicle>, LinkedList<Point>> setVehiclesPath(final Set<Vehicle> vehicles, final SimpleDirectedWeightedGraph<Cell, DefaultWeightedEdge> mergedLane, final Grid<Cell> grid) {
        Set<Vehicle> list = new HashSet<>();
        LinkedList<Point> vehiclePath = new LinkedList<>();
        List<DefaultWeightedEdge> edges;
        Map<Set<Vehicle>, LinkedList<Point>> carPath = new HashMap<>();

        if  (this.checkVehicles) {
            for (Vehicle vehicle: vehicles) {
                vehiclePath.clear();
                list.clear();
                if (!carPath.isEmpty()) {
                    for (Entry<Set<Vehicle>, LinkedList<Point>> entry: carPath.entrySet()) {
                        if (entry.getValue().getFirst().equals(vehicle.getDeparture()) && entry.getValue().getLast().equals(vehicle.getDestination())) {
                            entry.getKey().add(vehicle);
                        } else {
                             edges = DijkstraShortestPath.findPathBetween(mergedLane, grid.getElement(vehicle.getDeparture()), grid.getElement(vehicle.getDestination()));
                             edges.stream().forEach(edge -> vehiclePath.add(mergedLane.getEdgeSource(edge).getPosition()));
                             vehiclePath.add(vehicle.getDestination());
                             list.add(vehicle);
                             carPath.put(list, new LinkedList<Point>(vehiclePath));
                        }
                    }
                } else {
                    edges = DijkstraShortestPath.findPathBetween(mergedLane, grid.getElement(vehicle.getDeparture()), grid.getElement(vehicle.getDestination()));
                    edges.stream().forEach(edge -> vehiclePath.add(mergedLane.getEdgeSource(edge).getPosition()));
                    vehiclePath.add(vehicle.getDestination());
                    list.add(vehicle);
                    carPath.put(new HashSet<Vehicle>() {
                       private static final long serialVersionUID = 1L;
                       {
                        add(vehicle);
                       }}, new LinkedList<Point>(vehiclePath));
                }
            }
       } else {
            throw new IllegalStateException("Vehicles haven't been created!");
       }
        return carPath;
    }

    /**
     * 
     * @param vehicle that have been set the Path
     * @param carPath Map where there's a list of the Vehicle that have the same Path
     * @param mergedLane the final Graph Lane
     * @return the Path of the vehicle
     */
    private  LinkedList<Point> findNewPath(final Vehicle vehicle, final SimpleDirectedWeightedGraph<Cell, DefaultWeightedEdge> mergedLane, final Grid<Cell> grid) {
        List<DefaultWeightedEdge> edges;
        LinkedList<Point> vehiclePath = new LinkedList<>();

        edges = DijkstraShortestPath.findPathBetween(mergedLane, grid.getElement(vehicle.getDeparture()), grid.getElement(vehicle.getDestination()));
        edges.stream().forEach(edge -> vehiclePath.add(mergedLane.getEdgeSource(edge).getPosition()));
        vehiclePath.add(vehicle.getDestination());

        return vehiclePath;
    }


    /**
     * 
     * @param roads
     * @return
     */
    private List<Point> findEnd(final Set<Road> roads) {

        List<Point> endPoints = new LinkedList<>();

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
    private Point findStart(final VehicleData vehicles, final Set<Road> roads) {
       Queue<Point> startPoint = new LinkedList<>();
       roads.stream().flatMap(i -> i.getRoads().entrySet().stream())
                     .flatMap(j -> j.getValue().stream())
                     .filter(k -> k.getSense().equals(vehicles.getSense()))
                     .forEach(l -> startPoint.add(l.getStart()));
 
      return startPoint.poll();
    }


    private Point findCrossRoad(final Grid<Cell> grid) {
        Map<Point, Cell> map = grid.getGenericMap();
       return map.entrySet().stream().filter(x -> x.getValue().getType().equals(Type.CROSSROAD)).findFirst().get().getKey();
     }


    public final Set<TrafficLight> createTrafficLights(final Set<RoadData> roads, final Grid<Cell> grid) {
        if (this.checkVehicles) {
            Set<TrafficLight> trafficLights = new HashSet<>();
            Point crossRoad = findCrossRoad(grid);

            for (RoadData r : roads) {
                switch (r.getLanesNumber()) {
                case 1:
                    trafficLights.addAll(oneLaneRoadsForTrafficLights(r, crossRoad));
                    break;

                case 2:
                    trafficLights.addAll(twoLaneRoadsForTrafficLights(r, crossRoad));
                    break;
                default:
                    break;
                }
            }
            return trafficLights;
        } else {
            throw new IllegalStateException("Vehicles haven't been created!");
        }
    }

    private Set<TrafficLight> oneLaneRoadsForTrafficLights(final RoadData r, final Point crossRoad) {
        Set<TrafficLight> trafficLights = new HashSet<>();
        switch (r.getSense()) {
        case NORTH_SOUTH:
            TrafficLight trafficLightNorth = TrafficLightImpl.createTrafficLight(crossRoad.translateY(-1),  r.getSense());
            trafficLights.add(trafficLightNorth);
            break;
        case SOUTH_NORTH:
            TrafficLight trafficLightSouth = TrafficLightImpl.createTrafficLight(crossRoad.translateY(-1), r.getSense());
            trafficLights.add(trafficLightSouth);
            break;
        case WEST_EAST:
            TrafficLight trafficLightWest = TrafficLightImpl.createTrafficLight(crossRoad.translateX(-1), r.getSense());
            trafficLights.add(trafficLightWest);
            break;
        case EAST_WEST:
            TrafficLight trafficLightEast = TrafficLightImpl.createTrafficLight(crossRoad.translateX(1), r.getSense());
            trafficLights.add(trafficLightEast);
            break;
        default:
            break;
        }

        return trafficLights;
    }

    private Set<TrafficLight> twoLaneRoadsForTrafficLights(final RoadData r, final Point crossRoad) {
        Set<TrafficLight> trafficLights = new HashSet<>();
        switch (r.getSense()) {
        case NORTH_SOUTH:
            TrafficLight trafficLightNorth = TrafficLightImpl.createTrafficLight(crossRoad.translateY(1), r.getSense());
            trafficLights.add(trafficLightNorth);

            TrafficLight trafficLightSouth = TrafficLightImpl.createTrafficLight(crossRoad.translateY(-1), DirOfMovement.SOUTH_NORTH);
            trafficLights.add(trafficLightSouth);
            break;

        case SOUTH_NORTH:
            TrafficLight trafficLightSouth2 = TrafficLightImpl.createTrafficLight(crossRoad.translateY(-1), r.getSense());
            trafficLights.add(trafficLightSouth2);

            TrafficLight trafficLightNorth2 = TrafficLightImpl.createTrafficLight(crossRoad.translateY(1), DirOfMovement.NORTH_SOUTH);
            trafficLights.add(trafficLightNorth2);
            break;

        case WEST_EAST:
            TrafficLight trafficLightWest = TrafficLightImpl.createTrafficLight(crossRoad.translateX(-1), r.getSense());
            trafficLights.add(trafficLightWest);

            TrafficLight trafficLightEast = TrafficLightImpl.createTrafficLight(crossRoad.translateX(1), DirOfMovement.EAST_WEST);
            trafficLights.add(trafficLightEast);
            break;

        case EAST_WEST:
            TrafficLight trafficLightEast2 = TrafficLightImpl.createTrafficLight(crossRoad.translateX(1), r.getSense());
            trafficLights.add(trafficLightEast2);

            TrafficLight trafficLightWest2 = TrafficLightImpl.createTrafficLight(crossRoad.translateX(-1), DirOfMovement.WEST_EAST);
            trafficLights.add(trafficLightWest2);
            break;

        default:
            break;
        }

        return trafficLights;
    }

}

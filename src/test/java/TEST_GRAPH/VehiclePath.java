package TEST_GRAPH;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

import org.jgrapht.alg.DijkstraShortestPath;
import org.jgrapht.graph.DefaultWeightedEdge;
import org.jgrapht.graph.SimpleDirectedWeightedGraph;

import model.entities.vehicle.Vehicle;
import model.environment.Point;
import model.environment.cell.Cell;
import model.environment.grid.Grid;

public class VehiclePath {

    public void setVehiclesPath(final Vehicle vehicle, final Map<Set<Vehicle>, LinkedList<Point>> carPath, final SimpleDirectedWeightedGraph<Cell, DefaultWeightedEdge> mergedLane, final Grid<Cell> grid) {
        Set<Vehicle> list = new HashSet<>();
        boolean added = false;
             
               for (Entry<Set<Vehicle>, LinkedList<Point>> entry: carPath.entrySet()) {
                   if (entry.getValue().getFirst().equals(vehicle.getDeparture()) && entry.getValue().getLast().equals(vehicle.getDestination())) {
                       entry.getKey().add(vehicle);
                       added = true;
                   }
               }
               if (!added || carPath.isEmpty()) {
                   list.add(vehicle);
                   carPath.put(list, new LinkedList<>(this.findNewPath(vehicle, mergedLane, grid)));
               }
           
    }

    private  LinkedList<Point> findNewPath(final Vehicle vehicle, final SimpleDirectedWeightedGraph<Cell, DefaultWeightedEdge> mergedLane, final Grid<Cell> grid) {
        List<DefaultWeightedEdge> edges;
        LinkedList<Point> vehiclePath = new LinkedList<>();

        edges = DijkstraShortestPath.findPathBetween(mergedLane, grid.getElement(vehicle.getDeparture()), grid.getElement(vehicle.getDestination()));
        edges.stream().forEach(edge -> vehiclePath.add(mergedLane.getEdgeSource(edge).getPosition()));
        vehiclePath.add(vehicle.getDestination());

        return vehiclePath;
    }

}

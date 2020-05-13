package model;

import java.util.LinkedList;
import java.util.Map;
import java.util.Set;

import org.jgrapht.graph.DefaultWeightedEdge;
import org.jgrapht.graph.SimpleDirectedWeightedGraph;

import controller.data.RoadData;
import controller.data.VehicleGroupData;
import model.entities.road.Road;
import model.entities.trafficlight.PhaseManager;
import model.entities.trafficlight.TrafficLight;
import model.entities.trafficlight.TrafficLight.Phase;
import model.entities.vehicle.Vehicle;
import model.environment.Point;
import model.environment.cell.Cell;
import model.environment.grid.Grid;

public interface EntityFactory {

    void check();

    Grid<Cell> createGrid(int gridWidth, int gridHeight);

    Set<Road> createRoads(Set<RoadData> allRoads, Grid<Cell> grid);    

    SimpleDirectedWeightedGraph<Cell, DefaultWeightedEdge> createGraph(Set<Road> roads);

    Set<Vehicle> createVehicles(Set<VehicleGroupData> vehicles, Set<Road> roads);

    void setVehiclesPath(Vehicle vehicle, Map<Set<Vehicle>, LinkedList<Point>> carPath, SimpleDirectedWeightedGraph<Cell, DefaultWeightedEdge> mergedLane, Grid<Cell> grid);

    Point findCrossRoad(Grid<Cell> grid);
    Set<TrafficLight> createTrafficLights(Set<RoadData> roads, Grid<Cell> grid);

    PhaseManager<Phase> createPhaseManager(Set<TrafficLight> trafficLights);
}


package model;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang3.tuple.Pair;
import org.jgrapht.graph.DefaultWeightedEdge;
import org.jgrapht.graph.SimpleDirectedWeightedGraph;

import controller.io.data.ScenarioData;
import model.rules.DriverSight;
import model.observer.Observer;
import model.rules.StandardDriverBehaviour;
import model.entities.road.Road;
import model.entities.vehicle.Vehicle;
import model.environment.cell.Cell;
import model.environment.grid.Grid;


public class BasicScenarioImpl implements BasicScenario, Observer {


    private RulesDatabase database;
    private DriverSight sight;
    private StandardDriverBehaviour behaviour;
    
    private ScenarioData infoScenario;
    private Grid<Cell> grid;
    private Set<Road> roads;
    private Set<Vehicle> vehicles;
    private EntityFactory factory;
    private SimpleDirectedWeightedGraph<Cell, DefaultWeightedEdge> mergedLane;
    private Map<List<Vehicle>, LinkedList<Pair<Integer, Integer>>> carPaths;

 
    public BasicScenarioImpl() {
        this.carPaths = new HashMap<>();
        this.roads = new HashSet<>();
        this.vehicles = new HashSet<>();
        this.mergedLane = new SimpleDirectedWeightedGraph<Cell, DefaultWeightedEdge>(DefaultWeightedEdge.class);
        this.carPaths = new HashMap<>();
        this.factory = new EntityFactory();
    }

    @Override
    public void createEntities() {
        this.factory.check();
        this.grid = this.factory.createGrid(ModelConstraints.GRIDWIDTH, ModelConstraints.GRIDHEIGTH);
        this.roads = this.factory.createRoads(infoScenario.getRoads(), grid);
        this.mergedLane = this.factory.createGraph(roads);
        this.vehicles = this.factory.createVehicles(infoScenario.getVehicles(), roads);
        this.vehicles.forEach(vehicle ->  this.factory.setVehiclesPath(vehicle, carPaths, mergedLane, grid));
       
    }

    public void createRulesDataBase() {
        this.database = new RulesDatabase(this.vehicles);
        this.sight = new DriverSight();
        this.behaviour = new StandardDriverBehaviour(sight, database);
        this.database.register(behaviour);
        this.database.modidyVehicleList(getVehicles());

    }

    @Override
    public void update(Object object) {
       this.infoScenario = (ScenarioData) object;

    }

}

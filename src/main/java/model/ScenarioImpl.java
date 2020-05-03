package model;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.jgrapht.graph.DefaultWeightedEdge;
import org.jgrapht.graph.SimpleDirectedWeightedGraph;

import controller.data.ScenarioData;
import model.rules.DriverSight;
import model.observer.Observer;
import model.rules.StandardDriverBehaviour;
import model.rules.sight.DriverSight;
import model.rules.utils.RulesDatabase;
import model.entities.road.Road;
import model.entities.vehicle.Vehicle;
import model.environment.Point;
import model.environment.cell.Cell;
import model.environment.grid.Grid;


public class ScenarioImpl implements Scenario {


    private RulesDatabase database;
    private ScenarioData infoScenario;
    private Grid<Cell> grid;
    private Set<Road> roads;
    private Set<Vehicle> vehicles;
    private EntityFactory factory;
    private SimpleDirectedWeightedGraph<Cell, DefaultWeightedEdge> mergedLane;
    private Map<List<Vehicle>, LinkedList<Point>> carPaths;

 
    public ScenarioImpl() {
        this.carPaths = new HashMap<>();
        this.roads = new HashSet<>();
        this.vehicles = new HashSet<>();
        this.mergedLane = new SimpleDirectedWeightedGraph<Cell, DefaultWeightedEdge>(DefaultWeightedEdge.class);
        this.carPaths = new HashMap<>();
        this.factory = new EntityFactory();
    }


    public final void createEntities() {
        this.factory.check();
        this.grid = this.factory.createGrid(ModelConstraints.GRID_WIDTH, ModelConstraints.GRID_HEIGTH);
        this.roads = this.factory.createRoads(infoScenario.getRoads(), grid);
        this.mergedLane = this.factory.createGraph(roads);
        this.vehicles = this.factory.createVehicles(infoScenario.getVehicles(), roads);
        this.vehicles.forEach(vehicle ->  this.factory.setVehiclesPath(vehicle, carPaths, mergedLane, grid));
    }


    public final void createRulesDatabase() {
        this.database = new RulesDatabase();
        this.sight = new DriverSight();
        this.behaviour = new StandardDriverBehaviour(sight, carPaths); //qui va passato anche un set di trafficlight
        this.database.register(behaviour);
        this.database.modifyVehicleList(getVehicles());

    }

    private Set<Vehicle> getVehicles() {
        return this.vehicles;
    }

    public final void update(final Object object) {
       this.infoScenario = (ScenarioData) object;
    }

    /**
     * @return the database
     */
    public RulesDatabase getDatabase() {
        return database;
    }

    private DriverSight sight;
    private StandardDriverBehaviour behaviour;

    /**
     * @return the behaviour
     */
    public StandardDriverBehaviour getBehaviour() {
        return behaviour;
    }

}

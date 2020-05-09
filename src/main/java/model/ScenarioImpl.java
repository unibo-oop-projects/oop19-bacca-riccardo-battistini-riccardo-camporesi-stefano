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
import model.rules.StandardDriverBehaviour;
import model.rules.sight.DriverSight;
import model.rules.utils.RulesDatabase;
import utils.Log;
import view.View;
import view.utils.ControllerVariablesNames;
import model.entities.road.Road;
import model.entities.trafficlight.TrafficLight;
import model.entities.vehicle.Vehicle;
import model.environment.Point;
import model.environment.cell.Cell;
import model.environment.grid.Grid;
import static constraints.GridConstraints.*;


public class ScenarioImpl implements Scenario {

    private RulesDatabase database;
    private ScenarioData infoScenario;
    private Grid<Cell> grid;
    private Set<Road> roads;
    private Set<TrafficLight> trafficLights;
    private Set<Vehicle> vehicles;
    private final EntityFactory factory;
    private SimpleDirectedWeightedGraph<Cell, DefaultWeightedEdge> mergedLane;
    private final Map<Set<Vehicle>, LinkedList<Point>> carPaths;
    private DriverSight sight;
    private StandardDriverBehaviour behaviour;
    private final UpdateStrategy updateStrategy;
    private ScenarioStatus status;
 
    public ScenarioImpl() {
        this.carPaths = new HashMap<>();
        this.roads = new HashSet<>();
        this.vehicles = new HashSet<>();
        this.mergedLane = new SimpleDirectedWeightedGraph<Cell, DefaultWeightedEdge>(DefaultWeightedEdge.class);
        this.carPaths = new HashMap<>();
        this.factory = new EntityFactory();
        this.setTrafficLights(new HashSet<>());
        this.updateStrategy = new UpdateStrategyImpl();
    }

    @Override
    public final void createEntities() {
        this.factory.check();
        this.grid = this.factory.createGrid(GRID_WIDTH, GRID_HEIGHT);
        this.roads = this.factory.createRoads(infoScenario.getRoads(), grid);
        this.mergedLane = this.factory.createGraph(roads);
        this.vehicles = this.factory.createVehicles(infoScenario.getVehicles(), roads);
        this.vehicles.forEach(vehicle -> this.factory.setVehiclesPath(vehicle, carPaths, mergedLane, grid));
        this.setTrafficLights(this.factory.createTrafficLights(this.infoScenario.getRoads(), grid));
        this.database.modifyScenarioInstance(this);
    }

    @Override
    public final void createRulesDatabase() {
        this.database = new RulesDatabase();
        this.sight = new DriverSight();
        this.behaviour = new StandardDriverBehaviour(sight); //qui va passato anche un set di trafficlight
        this.database.register(behaviour);
        this.database.modifyScenarioInstance(this);

    }

    @Override
    public void setInfo(final ScenarioData infoScenario) {
       this.infoScenario = infoScenario;
    }

    /**
     * @return the database
     */
    @Override
    public RulesDatabase getDatabase() {
        return database;
    }

    /**
     * @return the behaviour
     */
    public StandardDriverBehaviour getBehaviour() {
        return behaviour;
    }

    /**
     * @return vehicles
     */
    public Set<Vehicle> getVehicles() {
        return this.vehicles;
    }


    /**
     * @param vehicles the vehicles to set
     */
    public void setVehicles(final Set<Vehicle> vehicles) {
        this.vehicles = vehicles;
        this.database.modifyScenarioInstance(this);
    }


    /**
     * @return the carPaths
     */
    public Map<Set<Vehicle>, LinkedList<Point>> getCarPaths() {
        return carPaths;
    }


    /**
     * @return the trafficLights
     */
    public Set<TrafficLight> getTrafficLights() {
        return trafficLights;
    }


    /**
     * @param trafficLights the trafficLights to set
     */
    public void setTrafficLights(final Set<TrafficLight> trafficLights) {
        this.trafficLights = trafficLights;
    }

    /**
     * 
     */
    @Override
    public void update(final double deltaTime, final Map<ControllerVariablesNames, Double> parameters) {
        Log.getConsoleLogger().debug("{} time passed since the last update", deltaTime);
        updateStrategy.update();
    }

    public final Point getCrossRoad() {
        return this.factory.findCrossRoad(this.grid);
    }

    @Override
    public ScenarioStatus getStatus() {

        return this.status;
    }

    @Override
    public void setStatus(final ScenarioStatus status) {
        this.status = status;
    }

    public void initializeScenario() {
        this.setStatus(ScenarioStatus.SETUP);
    }

    @Override
    public Grid<Cell> getGrid() {
        return grid;
    }
    
    /**
     * @return the factory
     */
    public EntityFactory getFactory() {
        return factory;
    }

}

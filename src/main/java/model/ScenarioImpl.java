package model;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;

import org.jgrapht.graph.DefaultWeightedEdge;
import org.jgrapht.graph.SimpleDirectedWeightedGraph;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import controller.data.ScenarioData;
import model.rules.StandardDriverBehaviour;
import model.rules.sight.DriverSight;
import model.rules.utils.RulesDatabase;
import view.ViewImpl;
import model.entities.road.Road;
import model.entities.trafficlight.PhaseManager;
import model.entities.trafficlight.TrafficLight;
import model.entities.trafficlight.TrafficLight.Phases;
import model.entities.vehicle.Vehicle;
import model.environment.Point;
import model.environment.cell.Cell;
import model.environment.grid.Grid;
import static constraints.GridConstraints.GRID_HEIGHT;
import static constraints.GridConstraints.GRID_WIDTH;

public class ScenarioImpl implements Scenario {

    private static final Logger LOGGER = LoggerFactory.getLogger(ViewImpl.class);

    private VehicleQueue vehicleQueue;
    private RulesDatabase database;
    private ScenarioData infoScenario;
    private Grid<Cell> grid;
    private Set<Road> roads;
    private Set<TrafficLight> trafficLights;
    private Set<Vehicle> vehicles;
    private final EntityFactory factory;
    private SimpleDirectedWeightedGraph<Cell, DefaultWeightedEdge> mergedLane;
    private Map<Set<Vehicle>, LinkedList<Point>> carPaths;
    private DriverSight sight;
    private StandardDriverBehaviour behaviour;
    private ScenarioStatus status;
    private PhaseManager<Phases> phMan;

    public ScenarioImpl() {
        this.carPaths = new HashMap<>();
        this.roads = new HashSet<>();
        this.vehicles = new HashSet<>();
        this.mergedLane = new SimpleDirectedWeightedGraph<>(DefaultWeightedEdge.class);
        this.carPaths = new HashMap<>();
        this.factory = new EntityFactoryImpl();
        this.trafficLights = new HashSet<>();
    }

    @Override
    public final void createEntities() {
        this.factory.check();
        this.grid = this.factory.createGrid(GRID_WIDTH, GRID_HEIGHT);
        this.roads = this.factory.createRoads(this.infoScenario.getRoads(), this.grid);
        this.mergedLane = this.factory.createGraph(this.roads);
        this.vehicles = this.factory.createVehicles(this.infoScenario.getVehicles(), this.roads);
        this.vehicles
            .forEach(vehicle -> this.factory.setVehiclesPath(vehicle, this.carPaths, this.mergedLane, this.grid));
        this.setTrafficLights(this.factory.createTrafficLights(this.infoScenario.getRoads(), this.grid));
        this.phMan = this.factory.createPhaseManager(this.trafficLights, infoScenario.getTrafficLight());
        this.database.modifyScenarioInstance(this);
        this.vehicleQueue.attachToLane();
    }

    @Override
    public final void createRulesDatabase() {
        this.database = new RulesDatabase();
        this.vehicleQueue = new VehicleQueueImpl();
        this.sight = new DriverSight();
        this.behaviour = new StandardDriverBehaviour(this.sight); // qui va passato anche un set di trafficlight
        this.database.register(this.behaviour);
        this.database.register(this.vehicleQueue);
    }

    /**
     *
     */
    @Override
    public void setInfo(final ScenarioData infoScenario) {
        this.infoScenario = infoScenario;
    }

    /**
     * @return the database
     */
    @Override
    public RulesDatabase getDatabase() {
        return this.database;
    }

    /**
     * @return the behaviour
     */
    @Override
    public StandardDriverBehaviour getBehaviour() {
        return this.behaviour;
    }

    /**
     * @return vehicles
     */
    @Override
    public Set<Vehicle> getVehicles() {
        return this.vehicles;
    }

    /**
     * @param vehicles the vehicles to set
     */
    @Override
    public void setVehicles(final Set<Vehicle> vehicles) {
        this.vehicles = vehicles;
        this.database.modifyScenarioInstance(this);
    }

    /**
     * @return the carPaths
     */
    @Override
    public Map<Set<Vehicle>, LinkedList<Point>> getCarPaths() {
        return this.carPaths;
    }

    /**
     * @return the trafficLights
     */
    @Override
    public Set<TrafficLight> getTrafficLights() {
        return this.trafficLights;
    }

    /**
     * @param trafficLights the trafficLights to set
     */
    @Override
    public void setTrafficLights(final Set<TrafficLight> trafficLights) {
        this.trafficLights = trafficLights;
    }

    /**
     *
     */
    @Override
    public void update() {
        vehicleQueue.update();
        vehicleQueue.flush();
        this.phMan.update();
        this.database.modifyScenarioInstance(this);
        this.behaviour.roadSight();
    }

    @Override
    public final Point getCrossRoad() {
        return this.factory.findCrossRoad(this.grid);
    }

    /**
     *
     */
    @Override
    public ScenarioStatus getStatus() {

        return this.status;
    }

    /**
     *
     */
    @Override
    public void setStatus(final ScenarioStatus status) {
        this.status = status;
    }

    /**
     *
     */
    @Override
    public void initializeScenario() {
        this.setStatus(ScenarioStatus.SETUP);
    }

    /**
     *
     */
    @Override
    public Grid<Cell> getGrid() {
        return this.grid;
    }

    /**
     * @return the factory
     */
    public EntityFactory getFactory() {
        return this.factory;
    }

    /**
     * @return the roads
     */
    public Set<Road> getRoads() {
        return roads;
    }

    /**
     * @return the phase manager
     */
    @Override
    public PhaseManager<Phases> getPhaseManager() {
        return phMan;
    }

}

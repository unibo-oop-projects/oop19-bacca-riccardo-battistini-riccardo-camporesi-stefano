package test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;

import org.jgrapht.graph.DefaultWeightedEdge;
import org.jgrapht.graph.SimpleDirectedWeightedGraph;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import constraints.CellConstraints;
import constraints.VehicleConstraints;
import controller.ParametersHolder;
import controller.data.ScenarioData;
import model.EntityFactory;
import model.EntityFactoryImpl;
import model.entities.road.Road;
import model.entities.vehicle.Vehicle;
import model.environment.Point;
import model.environment.cell.Cell;
import model.environment.cell.CellImpl;
import model.environment.grid.Grid;
import model.environment.grid.GridFactoryImpl;
import view.utils.ControllerVariablesNames;

import static constraints.GridConstraints.GRID_HEIGHT;
import static constraints.GridConstraints.GRID_WIDTH;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestEntityFactory {
    
  private Map<ControllerVariablesNames, Double> parameters;
  private ParametersHolder param;
  private ScenarioData scenario;
  private EntityFactory factory;
  private Grid<Cell> grid;
  private Set<Road> roads;
  private SimpleDirectedWeightedGraph<Cell, DefaultWeightedEdge> mergedLane;
  private Set<Vehicle> vehicles;
  private Map<Set<Vehicle>, LinkedList<Point>> vehiclePath;

  /**
   * test the creation of the entity
   */
  @BeforeEach
  public final void initialize() {

      this.parameters = new HashMap<>();
      this.scenario = new ScenarioData();
      this.factory = new EntityFactoryImpl();
      this.roads = new HashSet<>();
      this.mergedLane = new SimpleDirectedWeightedGraph<>(DefaultWeightedEdge.class);
      this.vehicles = new HashSet<>();
      this.vehiclePath = new HashMap<>();

      this.parameters.put(ControllerVariablesNames.NORTH, 3.0);
      this.parameters.put(ControllerVariablesNames.SOUTH, 5.0);
      this.parameters.put(ControllerVariablesNames.WEST, 0.0);
      this.parameters.put(ControllerVariablesNames.EAST, 2.0);
      this.parameters.put(ControllerVariablesNames.NLANES, 2.0);
      this.parameters.put(ControllerVariablesNames.MAXVEL, 6.0);
      this.parameters.put(ControllerVariablesNames.GREENLIGHT, 5.0);
      
      this.param = new ParametersHolder(parameters);
      this.param.createScenario();
      this.scenario = param.getScenarioData();


  }
  @Test
  public void testFactory() {
      this.factory.check();

      this.grid = factory.createGrid(GRID_WIDTH, GRID_HEIGHT);
      assertEquals(new GridFactoryImpl().create(GRID_WIDTH, GRID_WIDTH).getGenericMap(), grid.getGenericMap());

      this.roads = factory.createRoads(scenario.getRoads(), grid);
      assertEquals(CellConstraints.CROSSROAD, grid.getGenericMap().get(Point.of(39, 39)).getType());
      assertEquals(CellConstraints.CROSSROAD, grid.getGenericMap().get(Point.of(39, 40)).getType());
      assertEquals(CellConstraints.CROSSROAD, grid.getGenericMap().get(Point.of(40, 39)).getType());
      assertEquals(CellConstraints.CROSSROAD, grid.getGenericMap().get(Point.of(40, 40)).getType());
      assertEquals(2, roads.size());

      this.mergedLane = factory.createGraph(roads);
      assertEquals(true, mergedLane.containsEdge(grid.getElement(Point.of(39, 40)),grid.getElement(Point.of(39, 39)))); //nord incrocia sia est che ovest
      assertEquals(true, mergedLane.containsEdge(grid.getElement(Point.of(40, 39)),grid.getElement(Point.of(40, 40)))); // sud incrocia sia est che ovest
      assertEquals(false, mergedLane.containsEdge(grid.getElement(Point.of(40, 40)),grid.getElement(Point.of(40, 39)))); //grafo orientato quindi non esistono archi per tonare indietro
      assertEquals(false, mergedLane.containsEdge(grid.getElement(Point.of(39, 39)),grid.getElement(Point.of(39, 40))));

      this.vehicles = factory.createVehicles(scenario.getVehicles(), roads);
      for (Vehicle vehicle : vehicles) {
          assertEquals(VehicleConstraints.Status.ENTERING, vehicle.getStatus());
          assertEquals(CellConstraints.START, grid.getElement(vehicle.getDeparture()).getType());
          assertEquals(CellConstraints.END, grid.getElement(vehicle.getDestination()).getType());
      }
      
  }
 
  @Test(IllegalStateException.class)
  public void listStringTest() {
      this.factory.check();
      Assertions.assertThrows(IllegalStateException.class);

  }

}

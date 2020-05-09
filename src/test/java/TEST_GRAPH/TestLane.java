package TEST_GRAPH;

import static constraints.VehicleConstraints.AREA_OF_CONTROL;
import static constraints.VehicleConstraints.MIN_VELOCITY;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.stream.Collectors;

import org.apache.commons.lang3.tuple.Pair;
import org.jgrapht.Graphs;
import org.jgrapht.graph.DefaultWeightedEdge;
import org.jgrapht.graph.SimpleDirectedWeightedGraph;

import com.google.common.graph.Graph;

import constraints.DirOfMovement;
import model.entities.lane.Lane;
import model.entities.lane.LaneImpl;
import model.entities.vehicle.Vehicle;
import model.entities.vehicle.VehicleBuilder;
import model.entities.vehicle.Vehicle.Status;
import model.environment.Point;
import model.environment.cell.Cell;
import model.environment.cell.Cell.Type;
import model.environment.cell.CellImpl;
import model.environment.grid.Grid;
import model.environment.grid.GridFactory;
import model.environment.grid.GridFactoryImpl;
import model.environment.grid.GridImpl;


public class TestLane {

    public static void main(String[] args) {
      
   /*   GridFactory c = new GridFactoryImpl();
      Grid<Cell> grid = c.create(20, 20);
      
      for(int i = 0; i<=20 ; i++) {
          for(int j=0 ; j<=20 ; j++) {
              grid.setColumn(j, new CellImpl(Type.SIMPLE));
              grid.setRow(i, new CellImpl(Type.SIMPLE));
          }
      }
      

      Lane lane1 = new LaneImpl(Point.of(0, 10), Point.of(19, 10), grid);
      Lane lane2 = new LaneImpl(Point.of(10, 0), Point.of(10, 19), grid);

      SimpleDirectedWeightedGraph<Cell, DefaultWeightedEdge> lane = new SimpleDirectedWeightedGraph<Cell, DefaultWeightedEdge>(DefaultWeightedEdge.class);

      Graphs.addGraph(lane, lane1.getLane());
      Graphs.addGraph(lane, lane2.getLane());
     // System.out.print(lane.getAllEdges(grid.getCell(10, 10), grid.getCell(10, 11)));
     // System.out.println(lane.outgoingEdgesOf(grid.getCell(10, 10)));
     // System.out.println(lane2.getSense());
      //System.out.println(lane1.getLane().getAllEdges(grid.getCell(0, 10), grid.getCell(19, 10)));
      
    /*  Set<Vehicle> vehiclesSet = new HashSet<>();*/
      Map<Set<Vehicle>, LinkedList<Point>> carPath = new HashMap<>();
    /*  VehiclePath p = new VehiclePath();
      
      vehiclesSet.add(new VehicleBuilder()
              .setVelocity(MIN_VELOCITY + 1)
              .setAreaOfControl(AREA_OF_CONTROL)
              .setSense(DirOfMovement.WEST_EAST)
              .setStatus(Status.IDLE)
              .setDeparture(0,10)
              .setDestination(19,10)
              .build());
      
      vehiclesSet.add(new VehicleBuilder()
              .setVelocity(MIN_VELOCITY + 1)
              .setAreaOfControl(AREA_OF_CONTROL)
              .setSense(DirOfMovement.WEST_EAST)
              .setStatus(Status.IDLE)
              .setDeparture(0,10)
              .setDestination(19,10)
              .build());
      
      vehiclesSet.add(new VehicleBuilder()
              .setVelocity(MIN_VELOCITY + 1)
              .setAreaOfControl(AREA_OF_CONTROL)
              .setSense(DirOfMovement.SOUTH_NORTH)
              .setStatus(Status.IDLE)
              .setDeparture(10,0)
              .setDestination(19,10)
              .build());
      
      vehiclesSet.forEach(i -> p.setVehiclesPath(i, carPath, lane, grid));*/
      
      for(Entry<Set<Vehicle>, LinkedList<Point>> entry : carPath.entrySet()) {
          System.out.println("ciao");
      }
      System.out.println("cihguguyfo");
    }
}

package TEST_VEHICLE;

import static model.ModelConstraints.AREA_OF_CONTROL;
import static model.ModelConstraints.MIN_VELOCITY;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import org.jgrapht.graph.DefaultWeightedEdge;
import org.jgrapht.graph.SimpleDirectedWeightedGraph;

import model.EntityFactory;
import model.ModelConstraints.DirOfMovement;
import model.entities.vehicle.Vehicle;
import model.entities.vehicle.VehicleBuilder;
import model.environment.Point;
import model.environment.cell.Cell;
import model.environment.grid.Grid;

public class Test {

    public static void main(String[] args) {
       Set<Vehicle> vehicle = new HashSet<>();
       
       vehicle.add(new VehicleBuilder()
               .setVelocity(MIN_VELOCITY + 1)
               .setAreaOfControl(AREA_OF_CONTROL)
               .setSense(DirOfMovement.WEST_EAST)
               .setDeparture(0, 10)
               .setDestination(20, 10)
               .build());
       
    }
}

package TEST_GRAPH;

import java.util.stream.Collectors;

import org.apache.commons.lang3.tuple.Pair;
import org.jgrapht.Graphs;
import org.jgrapht.graph.DefaultWeightedEdge;
import org.jgrapht.graph.SimpleDirectedWeightedGraph;

import com.google.common.graph.Graph;

import model.Cell;
import model.Grid.Grid;
import model.Grid.GridImpl;
import model.entities.Lane;
import model.entities.LaneImpl;

public class TestLane {

    public static void main(String[] args) {

      Grid<Cell> grid = new GridImpl<>(20, 20);

      Lane lane1 = new LaneImpl(Pair.of(0, 10), Pair.of(19, 10), grid);
      Lane lane2 = new LaneImpl(Pair.of(10, 0), Pair.of(10, 19), grid);

      SimpleDirectedWeightedGraph<Cell, DefaultWeightedEdge> lane = new SimpleDirectedWeightedGraph<Cell, DefaultWeightedEdge>(DefaultWeightedEdge.class);

      Graphs.addGraph(lane, lane1.getLane());
      Graphs.addGraph(lane, lane2.getLane());
     // System.out.print(lane.getAllEdges(grid.getCell(10, 10), grid.getCell(10, 11)));
      System.out.println(lane.outgoingEdgesOf(grid.getCell(10, 10)));
     // System.out.println(lane2.getSense());
      //System.out.println(lane1.getLane().getAllEdges(grid.getCell(0, 10), grid.getCell(19, 10)));

    }

}

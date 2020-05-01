package TEST_GRAPH;

import java.util.LinkedList;
import java.util.List;

import org.apache.commons.lang3.tuple.Pair;
import org.jgrapht.Graph;
import org.jgrapht.Graphs;
import org.jgrapht.alg.DijkstraShortestPath;
import org.jgrapht.graph.DefaultWeightedEdge;
import org.jgrapht.graph.SimpleDirectedWeightedGraph;

import model.entities.road.Lane;
import model.entities.road.LaneImpl;
import model.environment.cell.Cell;
import model.environment.cell.Cell.Type;
import model.environment.grid.Grid;
import model.environment.grid.GridFactory;
import model.environment.grid.GridFactoryImpl;

public class TestDijkstra {

    public static void main(String[] args) {
         List<Pair<Integer, Integer>> list1 = new LinkedList<>();


         List<Type> list = new LinkedList<>();

         GridFactory factory = new GridFactoryImpl();
         Grid<Cell> grid = factory.createCellGrid(20, 20);

         Lane lane1 = new LaneImpl(Pair.of(0, 10), Pair.of(19, 10), grid);
         Lane lane2 = new LaneImpl(Pair.of(10, 0), Pair.of(10, 19), grid);

         SimpleDirectedWeightedGraph<Cell, DefaultWeightedEdge> lane = new SimpleDirectedWeightedGraph<Cell, DefaultWeightedEdge>(DefaultWeightedEdge.class);

         Graph<Cell, DefaultWeightedEdge> mm = new SimpleDirectedWeightedGraph<Cell, DefaultWeightedEdge>(DefaultWeightedEdge.class);


         Graphs.addGraph(lane, lane1.getLane());
         Graphs.addGraph(lane, lane2.getLane());

         List<DefaultWeightedEdge> sp = DijkstraShortestPath.findPathBetween(lane, grid.getElement(Pair.of(0, 10)), grid.getElement(Pair.of(10, 19)));
        // list1.add(Pair.of(0, 10));
         for(DefaultWeightedEdge e : sp) {

           list1.add(lane.getEdgeSource(e).getPosition());
         }

         for(int i = 0 ; i< list1.size() ; i++) {
             System.out.println(list1.get(i));
         }
    }

}

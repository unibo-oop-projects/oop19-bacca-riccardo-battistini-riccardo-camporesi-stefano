package TEST_GRAPH;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.commons.lang3.tuple.Pair;

import controller.io.ModelConstraints.DirOfMovement;
import model.CellImpl;
import model.Grid.Grid;
import model.Grid.GridImpl;
import model.Cell;
import model.Cell.Type;

import org.jgrapht.Graph;
import org.jgrapht.Graphs;
import org.jgrapht.ext.JGraphModelAdapter.DefaultCellFactory;
import org.jgrapht.graph.AbstractBaseGraph;
import org.jgrapht.graph.DefaultEdge;
import org.jgrapht.graph.DefaultWeightedEdge;
import org.jgrapht.graph.DirectedWeightedMultigraph;
import org.jgrapht.graph.SimpleDirectedWeightedGraph;

public class TestJGraph {

    public static void main(String[] args) {
       /* ImmutableValueGraph<Object, Object> graph = ValueGraphBuilder.directed().immutable().putEdgeValue(3, 5, 4)
                .putEdgeValue(5, 6, 2.0)
                .putEdgeValue(3, 6, 1.0)
                .build();

//System.out.println(graph.adjacentNodes(3));
//System.out.println(graph.edges());



ImmutableValueGraph<Object, Object> graph1 = ValueGraphBuilder.directed().immutable().putEdgeValue(Pair.of(2, 2),Pair.of(4, 2), 10.1)
.putEdgeValue(Pair.of(5, 7), Pair.of(2, 2), 3.0)
            .build();
//System.out.println(graph1.adjacentNodes(Pair.of(2, 2)));
//System.out.println(graph1.edges());

ImmutableValueGraph<Object, Object> graph2 = ValueGraphBuilder.directed().immutable().putEdgeValue(new CellImpl(Type.START,Pair.of(1, 1)),new CellImpl(Type.CONNECTION,Pair.of(2,2)), 4)
                 .putEdgeValue(new CellImpl(Type.CONNECTION,Pair.of(3, 3)),new CellImpl(Type.END,Pair.of(4, 4)), 3)
                 .build();

// System.out.println(graph2.edgeValue(new CellImpl(Type.START,Pair.of(1, 1)), new CellImpl(Type.CONNECTION, Pair.of(2, 2))));

    MutableValueGraph<Object, Object> graph3 = ValueGraphBuilder.directed().build();

    for (int i=0; i<10; i++) {
        graph3.putEdgeValue(i, i+1, 4);
    }

System.out.println(graph3);
*/

Grid<Cell> g = new GridImpl<Cell>(25, 25);

// ---
SimpleDirectedWeightedGraph<Cell, DefaultWeightedEdge> north_south = new SimpleDirectedWeightedGraph<Cell, DefaultWeightedEdge>(DefaultWeightedEdge.class);
for (int i = 0; i < 24; i++) {
    north_south.addVertex(g.getCell(13, i));
}

for (int i = 0; i < 23; i++) {
DefaultWeightedEdge d = new DefaultWeightedEdge();
north_south.addEdge(g.getCell(13, i), g.getCell(13, i+1),d);
((AbstractBaseGraph<Cell, DefaultWeightedEdge>) north_south).setEdgeWeight(d, 13);
}

SimpleDirectedWeightedGraph<Cell, DefaultWeightedEdge> west_east = new SimpleDirectedWeightedGraph<Cell, DefaultWeightedEdge>(DefaultWeightedEdge.class);
for (int i = 0; i < 24; i++) {
    west_east.addVertex(g.getCell(i, 13));
}

for (int i = 0; i < 23; i++) {
DefaultWeightedEdge d = new DefaultWeightedEdge();
west_east.addEdge(g.getCell(i, 13), g.getCell(i+1, 13),d);
((AbstractBaseGraph<Cell, DefaultWeightedEdge>) west_east).setEdgeWeight(d, 13);
}

// ---

/*
Lane horizontal = new LaneImpl(g.getCell(13, 0), g.getCell(13, 24), DirOfMovement.WEST_EAST, g);
Lane vertical = new LaneImpl(g.getCell(0, 13),g.getCell(24, 13), DirOfMovement.NORTH_SOUTH, g);

final int STWEIGHT = 1;
graph4 = horizontal.createGraph();
graph5 = vertical.createGraph();
*/
/*
List<Cell> ns_adj = new LinkedList<>();
List<Cell> we_adj = new LinkedList<>();

Set<Cell> ns_set = new HashSet<>();
Set<Cell> we_set = new HashSet<>();

Cell crossroadHorizontal = null;
Cell crossroadVertical = null;

ns_set = north_south.vertexSet();
we_set = west_east.vertexSet();

// horizontal
for (Cell c : ns_set) {
    if(c.getPosition().equals(Pair.of(13,13))) {
        ns_adj = Graphs.successorListOf(north_south, c);
        crossroadVertical = c;
    }
}

// vertical
for (Cell c : we_set) {
    if(c.getPosition().equals(Pair.of(13,13))) {
        we_adj = Graphs.successorListOf(west_east, c);
        crossroadHorizontal = c;
    }
}

List<Cell> list = ns_set.stream().collect(Collectors.toList());
List<Cell> list2 = we_set.stream().collect(Collectors.toList());
*/
//north_south.addVertex(g.getCell(13, i));
/*
//north_south.addVertex(crossroadVertical);
DefaultWeightedEdge d = new DefaultWeightedEdge();
north_south.addEdge(crossroadVertical, we_adj.get(0), d);
((AbstractBaseGraph<Cell, DefaultWeightedEdge>) north_south).setEdgeWeight(d, 13);

//west_east.addVertex(crossroadHorizontal);
DefaultWeightedEdge d2 = new DefaultWeightedEdge();
west_east.addEdge(crossroadHorizontal, ns_adj.get(0), d2);
((AbstractBaseGraph<Cell, DefaultWeightedEdge>) west_east).setEdgeWeight(d2, 13);

for (Cell c : ns_set) {
    if(c.getPosition().equals(Pair.of(13,13))) {
        ns_adj = Graphs.successorListOf(north_south, c);
        crossroadVertical = c;
    }
}

// vertical
for (Cell c : we_set) {
    if(c.getPosition().equals(Pair.of(13,13))) {
        we_adj = Graphs.successorListOf(west_east, c);
        crossroadHorizontal = c;
    }
}
*/
Graphs.addGraph(north_south, west_east);
Set<DefaultWeightedEdge> set = new HashSet<>();
set = north_south.getAllEdges(g.getCell(13, 13), g.getCell(14, 13));
//set = north_south.getAllEdges(g.getCell(13, 13), g.getCell(13, 14));
//System.out.println(set);
System.out.println(north_south.getAllEdges(g.getCell(13, 0), g.getCell(13, 1)));

//System.out.println(ns_set);
//System.out.println(ns_set);
    }

}

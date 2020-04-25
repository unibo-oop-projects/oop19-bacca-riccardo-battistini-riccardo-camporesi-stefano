package TEST_GRAPH;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.commons.lang3.tuple.Pair;

import com.google.common.graph.Graphs;
import com.google.common.graph.ImmutableValueGraph;
import com.google.common.graph.MutableValueGraph;
import com.google.common.graph.ValueGraph;
import com.google.common.graph.ValueGraphBuilder;

import controller.io.ModelConstraints.DirOfMovement;
import model.CellImpl;
import model.Grid.Grid;
import model.Grid.GridImpl;
import model.Cell;
import model.Cell.Type;

public class Test {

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
      MutableValueGraph<Cell,Integer> graph4 = ValueGraphBuilder.directed().allowsSelfLoops(true).build();
      MutableValueGraph<Cell,Integer> graph5 = ValueGraphBuilder.directed().allowsSelfLoops(true).build();

Grid<Cell> g = new GridImpl<Cell>(25, 25);

Lane horizontal = new LaneImpl(g.getCell(13, 0), g.getCell(13, 24), DirOfMovement.NORTH_SOUTH, g);
Lane vertical = new LaneImpl(g.getCell(0, 13),g.getCell(24, 13), DirOfMovement.WEST_EAST, g);

final int STWEIGHT = 1;
graph4 = horizontal.createGraph();
graph5 = vertical.createGraph();

Set<Cell> nodesGraph4 = new HashSet<>();
Set<Cell> nodesGraph5 = new HashSet<>();
Set<Cell> nodes2 = new HashSet<>();
Set<Cell> nodes3 = new HashSet<>();
Cell crossroad = null;
nodesGraph4 = graph4.nodes();
nodesGraph5 = graph5.nodes();

// horizontal
for (Cell c : nodesGraph4) {
    if(c.getPosition().equals(Pair.of(13,13))) {
        //nodes2 = Graphs.reachableNodes(graph4.asGraph(), c);
        nodes2 = graph4.successors(c);
        crossroad = c;
    }
}

List<Cell> list = nodes2.stream().collect(Collectors.toList());
graph5.putEdgeValue(crossroad, list.get(0), STWEIGHT);


// vertical
for (Cell c : nodesGraph5) {
    if(c.getPosition().equals(Pair.of(13,13))) {
        //nodes3 = Graphs.reachableNodes(graph5.asGraph(), c);
        nodes3 = graph5.successors(c);
        crossroad = c;
    }
}

List<Cell> list2 = nodes3.stream().collect(Collectors.toList());
graph4.putEdgeValue(crossroad, list2.get(0), STWEIGHT);


System.out.println(nodes2);
System.out.println(nodes3);
System.out.println(graph4);
System.out.println(graph5);

// long x=9;
// System.out.println((int)Math.ceil((double)x/2));
      
   }

}

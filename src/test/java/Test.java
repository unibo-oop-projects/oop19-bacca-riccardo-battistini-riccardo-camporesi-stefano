import org.apache.commons.lang3.tuple.Pair;

import com.google.common.graph.ImmutableValueGraph;
import com.google.common.graph.MutableValueGraph;
import com.google.common.graph.ValueGraphBuilder;


public class Test {

    public static void main(String[] args) {
        ImmutableValueGraph<Object, Object> graph = ValueGraphBuilder.directed().immutable().putEdgeValue(3, 5, 4)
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
for(int i=0; i<10; i++) {
graph3.putEdgeValue(i, i+1, 4);
}

// System.out.println(graph3);


// long x=9;
// System.out.println((int)Math.ceil((double)x/2));
    }

}

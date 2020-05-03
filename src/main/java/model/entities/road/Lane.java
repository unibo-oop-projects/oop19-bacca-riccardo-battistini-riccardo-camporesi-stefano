package model.entities.road;

import org.apache.commons.lang3.tuple.Pair;
import org.jgrapht.graph.DefaultWeightedEdge;
import org.jgrapht.graph.SimpleDirectedWeightedGraph;

import model.ModelConstraints.DirOfMovement;
import model.environment.cell.Cell;

public interface Lane {

    /**
     * 
     * @return sense of the lane
     */
    DirOfMovement getSense();

    /**
     * 
     * @return Immutable graph relative a lane
     */
    SimpleDirectedWeightedGraph<Cell, DefaultWeightedEdge> getLane();

    /**
     * @return the start  point of the lane
     */
    Pair<Integer, Integer> getStart();

    /**
    * @return the end point of the lane
    */
    Pair<Integer, Integer> getEnd();
}

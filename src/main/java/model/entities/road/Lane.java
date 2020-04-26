package model.entities.road;

import org.jgrapht.graph.DefaultWeightedEdge;
import org.jgrapht.graph.SimpleDirectedWeightedGraph;

import com.google.common.graph.ImmutableValueGraph;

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
}

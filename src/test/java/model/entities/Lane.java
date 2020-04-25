package model.entities;

import org.jgrapht.graph.DefaultWeightedEdge;
import org.jgrapht.graph.SimpleDirectedWeightedGraph;

import com.google.common.graph.ImmutableValueGraph;

import controller.io.ModelConstraints.DirOfMovement;
import model.Cell;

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

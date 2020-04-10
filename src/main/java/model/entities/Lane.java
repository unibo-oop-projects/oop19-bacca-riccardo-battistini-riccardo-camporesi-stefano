package model.entities;

import com.google.common.graph.ImmutableValueGraph;

import model.Cell;

public interface Lane {

/**
 * 
 * @return Immutable graph relative a lane
 */
ImmutableValueGraph<Cell, Integer> createGraph();
}

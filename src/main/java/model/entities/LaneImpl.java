package model.entities;

import com.google.common.graph.ImmutableValueGraph;
import com.google.common.graph.MutableValueGraph;
import com.google.common.graph.ValueGraphBuilder;

import controller.io.ModelConstraints.DirOfMovement;

import java.util.stream.Stream;

import org.apache.commons.lang3.tuple.Pair;

import model.Cell;
import model.CellImpl;
import model.Grid.Grid;
import model.Grid.GridImpl;
import model.Cell.Type;


/**
 * 
 * questa classe impiega un'interfaccia fluente, significa che ogni metodo restituisce un'istanza 
 * della stesa classe che si sta cercando di modificare, posso fare modifica parziali ad alcuni campi
 *
 */
public class LaneImpl implements Lane {

    private Cell start;
    private Cell end;
    private DirOfMovement sense;
    private Grid<Cell> grid;
    private  static final int STWEIGHT = 1;

public LaneImpl(final CellImpl start, final CellImpl end, final DirOfMovement sense, final GridImpl<Cell> grid) {
  this.start = start;
  this.end = end;
  this.sense = sense;
  this.grid = grid;
}

/**
 * 
 * @return a lane where cell start type and end type are set
 */
private Lane setStartEnd() {

  this.start.setType(Type.START);
  this.end.setType(Type.END);
  return this;
}

/**
 * 
 * @return lane where the type cell of the grahp are set
 */
private Lane setConnectCrossroad() {

this.refinedSet().filter(p -> p != start.getPosition())
                 .filter(p -> p != end.getPosition())
                 .map(p -> grid.getCell(p.getLeft(), p.getRight()))
                 .forEach(p -> p.setType(p.getType() == Type.CONNECTION ? Type.CROSSROAD : Type.CONNECTION));
 return this;
}

/**
 * 
 * @return the cell that need to be set
 */
private Stream<Pair<Integer, Integer>> refinedSet() {

  if (this.sense.equals(DirOfMovement.EAST_WEST) || this.sense.equals(DirOfMovement.WEST_EAST)) {

    return this.grid.getSet().filter(p -> p.getLeft().equals(start.getPosition().getLeft()));
  }

  else {

    return this.grid.getSet().filter(p -> p.getRight().equals(start.getPosition().getRight()));
  }
}

/**
 * 
 * @return the parameters needed to create graph
 */
private Pair<Integer, Integer> setParameters() {

  int x;
  int y;

    switch (sense) {

    case WEST_EAST : x = 0;
                     y = this.end.getPosition().getRight();
     break;
    case EAST_WEST : x = this.start.getPosition().getRight();
                     y = 0;
    break;
    case NORTH_SOUTH: x = 0; 
                      y = this.end.getPosition().getLeft();
    break;
    case SOUTH_NORTH: x = this.start.getPosition().getLeft();
                      y = 0;
    break;
    default:
        x = 0;
        y = 0;

    break;

    }
  return Pair.of(x, y);
}

/**
 *  {@inheritDoc}
 */
public ImmutableValueGraph<Cell, Integer> createGraph() {
  MutableValueGraph<Cell, Integer> lane = ValueGraphBuilder.directed().build();
  Pair<Integer, Integer> p = this.setParameters();
  this.setConnectCrossroad();
  this.setStartEnd();

  for (int i = p.getLeft(); i < p.getRight(); i++) {
     if (this.sense.equals(DirOfMovement.WEST_EAST)) { 
         lane.putEdgeValue(grid.getCell(end.getPosition().getLeft(), i), grid.getCell(end.getPosition().getLeft(), i + 1), STWEIGHT);
     }
     if (this.sense.equals(DirOfMovement.NORTH_SOUTH)) {
         lane.putEdgeValue(grid.getCell(i, end.getPosition().getRight()), grid.getCell(i + 1, end.getPosition().getRight()), STWEIGHT);
     }
  }

  for (int i = p.getLeft(); i > p.getRight(); i--) {
      if (this.sense.equals(DirOfMovement.EAST_WEST)) {
          lane.putEdgeValue(grid.getCell(end.getPosition().getLeft(), i), grid.getCell(end.getPosition().getLeft(), i - 1), STWEIGHT);
      }
      if (this.sense.equals(DirOfMovement.SOUTH_NORTH)) {
          lane.putEdgeValue(grid.getCell(i, end.getPosition().getRight()), grid.getCell(i - 1, end.getPosition().getRight()), STWEIGHT);
      }
  }

  return ImmutableValueGraph.copyOf(lane);
}
}




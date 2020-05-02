package model.entities.road;

import java.util.stream.Stream;

import org.apache.commons.lang3.tuple.Pair;
import org.jgrapht.graph.DefaultWeightedEdge;
import org.jgrapht.graph.SimpleDirectedWeightedGraph;

import model.ModelConstraints.DirOfMovement;
import model.environment.cell.Cell;
import model.environment.cell.Cell.Type;
import model.environment.grid.Grid;

/**
 * 
 * questa classe impiega un'interfaccia fluente, significa che ogni metodo restituisce un'istanza 
 * della stesa classe che si sta cercando di modificare, posso fare modifica parziali ad alcuni campi.
 *
 */
public class LaneImpl implements Lane {

    private Pair<Integer, Integer> start;
    private Pair<Integer, Integer> end;
    private DirOfMovement sense;
    private Grid<Cell> grid;
    private SimpleDirectedWeightedGraph<Cell, DefaultWeightedEdge> lane;
    private static final int STWEIGHT = 1;


public LaneImpl(final Pair<Integer, Integer> start, final Pair<Integer, Integer> end, final Grid<Cell> grid) {
  this.start = start;
  this.end = end;
  this.grid = grid;
  this.lane = new SimpleDirectedWeightedGraph<Cell, DefaultWeightedEdge>(DefaultWeightedEdge.class);
  this.findSense();
  this.createLane();
}

/**
 * 
 * @return the sense of the lane.
 */
private void findSense() {

  if (this.start.getLeft().equals(this.end.getLeft())) {
      this.sense = this.start.getRight() < this.end.getRight() ? DirOfMovement.SOUTH_NORTH : DirOfMovement.NORTH_SOUTH;

  }
  if (this.start.getRight().equals(this.end.getRight())) {
       this.sense = this.start.getLeft() < this.end.getLeft() ? DirOfMovement.WEST_EAST : DirOfMovement.EAST_WEST;


  }

}

/**
 * 
 * @return a lane where cell start type and end type are set.
 */
private Lane setStartEnd() {

  this.grid.getElement(start).setType(Type.START);
  this.grid.getElement(end).setType(Type.END);
  return this;
}

/**
 * 
 * @return lane where the type cell of the grahp are set.
 */
private Lane setConnectCrossroad() {

this.refinedSet().filter(p -> p != start)
                 .filter(p -> p != end)
                 .map(p -> grid.getElement(p))
                 .forEach(p -> p.setType(p.getType() == Type.CONNECTION ? Type.CROSSROAD : Type.CONNECTION));
 return this;
}

/**
 * 
 * @return the cell that need to be set.
 */
private Stream<Pair<Integer, Integer>> refinedSet() {

    if (this.sense.equals(DirOfMovement.EAST_WEST) || this.sense.equals(DirOfMovement.WEST_EAST)) {

        return this.grid.getKeyStream().filter(p -> p.getRight().equals(start.getRight()));
    }

  else {

    return this.grid.getKeyStream().filter(p -> p.getLeft().equals(start.getLeft()));
  }
}

/**
 * 
 * @return the parameters needed to create graph.
 */
private Pair<Integer, Integer> setParameters() {

  int x;
  int y;

   if (sense.equals(DirOfMovement.EAST_WEST) || sense.equals(DirOfMovement.WEST_EAST)) {
      x = this.start.getLeft();
      y = this.end.getLeft();
   }
   else {
       x = this.start.getRight();
       y = this.end.getRight(); 
   }
   return Pair.of(x, y);
}

/**
 *  create vertetice of the graph.
 */
private void createVertices() {
  Pair<Integer, Integer> p = this.setParameters();
 
  for (int i = p.getLeft(); i <= p.getRight(); i++) {
     if (this.sense.equals(DirOfMovement.WEST_EAST)) { 
         this.lane.addVertex(grid.getElement(Pair.of(i, end.getRight())));
     }
     if (this.sense.equals(DirOfMovement.SOUTH_NORTH)) {
         this.lane.addVertex(grid.getElement(Pair.of(end.getLeft(), i)));
     } 
  }

  for (int i = p.getLeft(); i >= p.getRight(); i--) {
      if (this.sense.equals(DirOfMovement.EAST_WEST)) {
          this.lane.addVertex(grid.getElement(Pair.of(i, end.getRight())));
      }
      if (this.sense.equals(DirOfMovement.NORTH_SOUTH)) {
          this.lane.addVertex(grid.getElement(Pair.of(end.getLeft(), i)));
      }
  }
}

/**
 * create adges of the graph.
 */
private void createEdges() {
   Pair<Integer, Integer> p = this.setParameters();

   for (int i = p.getLeft(); i < p.getRight(); i++) {
       if (this.sense.equals(DirOfMovement.WEST_EAST)) { 

          DefaultWeightedEdge d = new DefaultWeightedEdge(); 
          this.lane.addEdge(grid.getElement(Pair.of(i, end.getRight())), grid.getElement(Pair.of(i + 1, end.getRight())), d);
          this.lane.setEdgeWeight(d, STWEIGHT);
       }
       if (this.sense.equals(DirOfMovement.SOUTH_NORTH)) {

           DefaultWeightedEdge d = new DefaultWeightedEdge(); 
           this.lane.addEdge(grid.getElement(Pair.of(end.getLeft(), i)), grid.getElement(Pair.of(end.getLeft(), i + 1)), d);
           this.lane.setEdgeWeight(d, STWEIGHT);
       }
   }

   for (int i = p.getLeft(); i > p.getRight(); i--) {
       if (this.sense.equals(DirOfMovement.EAST_WEST)) {

           DefaultWeightedEdge d = new DefaultWeightedEdge(); 
             this.lane.addEdge(grid.getElement(Pair.of(i, end.getRight())), grid.getElement(Pair.of(i - 1, end.getRight())), d); 
             this.lane.setEdgeWeight(d, STWEIGHT);
       }
       if (this.sense.equals(DirOfMovement.NORTH_SOUTH)) {

           DefaultWeightedEdge d = new DefaultWeightedEdge();
           this.lane.addEdge(grid.getElement(Pair.of(end.getLeft(), i)), grid.getElement(Pair.of(end.getLeft(), i - 1)), d);
           this.lane.setEdgeWeight(d, STWEIGHT);
       }
   }
}

/**
 * create the lane.
 */
public void createLane() {
    this.setConnectCrossroad();
    this.setStartEnd();
    this.createVertices();
    this.createEdges();
}

/**
 *  {@inheritDoc}
 */
public DirOfMovement getSense() {
    return sense;
}

/**
 *  {@inheritDoc}
 */
public SimpleDirectedWeightedGraph<Cell, DefaultWeightedEdge> getLane() {
    return lane;
}

/**
 *  {@inheritDoc}
 */
public Pair<Integer, Integer> getStart() {
    return start;
}

 /**
  *  {@inheritDoc}
  */
public Pair<Integer, Integer> getEnd() {
    return end;
}

}




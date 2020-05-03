package model.entities.road;

import java.util.stream.Stream;

import org.jgrapht.graph.DefaultWeightedEdge;
import org.jgrapht.graph.SimpleDirectedWeightedGraph;

import model.ModelConstraints.DirOfMovement;
import model.ModelConstraints.Weather;
import model.environment.Point;
import model.environment.cell.Cell;
import model.environment.cell.Cell.Type;
import model.environment.grid.Grid;

/**
 * questa classe impiega un'interfaccia fluente, significa che ogni metodo restituisce un'istanza 
 * della stesa classe che si sta cercando di modificare, posso fare modifica parziali ad alcuni campi.
 */
public class LaneImpl implements Lane {

    private static final int WEIGHT = Weather.CLOUDY.getWeight();
    private Point start;
    private Point end;
    private DirOfMovement sense;
    private Grid<Cell> grid;
    private SimpleDirectedWeightedGraph<Cell, DefaultWeightedEdge> lane;

/**
 * 
 * @param start
 * @param end
 * @param grid
 */
public LaneImpl(final Point start, final Point end, final Grid<Cell> grid) {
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

  if (this.start.getX() == this.end.getX()) {
      this.sense = this.start.getY() < this.end.getY() ? DirOfMovement.SOUTH_NORTH : DirOfMovement.NORTH_SOUTH;
  }
  if (this.start.getY() == this.end.getY()) {
       this.sense = this.start.getX() < this.end.getX() ? DirOfMovement.WEST_EAST : DirOfMovement.EAST_WEST;
  }

}

/**
 * @return a lane where cell start type and end type are set.
 */
private Lane setStartEnd() {

  this.grid.getElement(start).setType(Type.START);
  this.grid.getElement(end).setType(Type.END);
  return this;
}

/**
 * @return lane where the type cell of the graph are set.
 */
private Lane setConnectCrossroad() {

this.refinedSet().filter(p -> p != start)
                 .filter(p -> p != end)
                 .map(p -> grid.getElement(p))
                 .forEach(p -> p.setType(p.getType() == Type.CONNECTION ? Type.CROSSROAD : Type.CONNECTION));
 return this;
}

/**
 * @return the cell that need to be set.
 */
private Stream<Point> refinedSet() {

    if (this.sense.equals(DirOfMovement.EAST_WEST) || this.sense.equals(DirOfMovement.WEST_EAST)) {

    return this.grid.getKeyStream().filter(p -> p.getY() == start.getY());
  }

  else {

    return this.grid.getKeyStream().filter(p -> p.getX() == start.getX());
  }
}

/**
 * @return the parameters needed to create the graph.
 */
private Point setParameters() {

  int x;
  int y;

   if (sense.equals(DirOfMovement.EAST_WEST) || sense.equals(DirOfMovement.WEST_EAST)) {
      x = this.start.getX();
      y = this.end.getX();
   }
   else {
       x = this.start.getY();
       y = this.end.getY(); 
   }
   return Point.of(x, y);
}

/**
 *  create vertices of the graph.
 */
private void createVertices() {
  Point p = this.setParameters();
 
  for (int i = p.getX(); i <= p.getY(); i++) {
     if (this.sense.equals(DirOfMovement.WEST_EAST)) { 
         this.lane.addVertex(grid.getElement(Point.of(i, end.getY())));
     }
     if (this.sense.equals(DirOfMovement.SOUTH_NORTH)) {
         this.lane.addVertex(grid.getElement(Point.of(end.getX(), i)));
     } 
  }

  for (int i = p.getX(); i >= p.getY(); i--) {
      if (this.sense.equals(DirOfMovement.EAST_WEST)) {
          this.lane.addVertex(grid.getElement(Point.of(i, end.getY())));
      }
      if (this.sense.equals(DirOfMovement.NORTH_SOUTH)) {
          this.lane.addVertex(grid.getElement(Point.of(end.getX(), i)));
      }
  }
}

/**
 * create edges of the graph.
 */
private void createEdges() {
   Point p = this.setParameters();

   for (int i = p.getX(); i < p.getY(); i++) {
       if (this.sense.equals(DirOfMovement.WEST_EAST)) { 

          DefaultWeightedEdge d = new DefaultWeightedEdge(); 
          this.lane.addEdge(grid.getElement(Point.of(i, end.getY())), grid.getElement(Point.of(i + 1, end.getY())), d);
          this.lane.setEdgeWeight(d, WEIGHT);
       }
       if (this.sense.equals(DirOfMovement.SOUTH_NORTH)) {

           DefaultWeightedEdge d = new DefaultWeightedEdge(); 
           this.lane.addEdge(grid.getElement(Point.of(end.getX(), i)), grid.getElement(Point.of(end.getX(), i + 1)), d);
           this.lane.setEdgeWeight(d, WEIGHT);
       }
   }

   for (int i = p.getX(); i > p.getY(); i--) {
       if (this.sense.equals(DirOfMovement.EAST_WEST)) {

           DefaultWeightedEdge d = new DefaultWeightedEdge(); 
           this.lane.addEdge(grid.getElement(Point.of(i, end.getY())), grid.getElement(Point.of(i - 1, end.getY())),d); 
           this.lane.setEdgeWeight(d, WEIGHT);
       }
       if (this.sense.equals(DirOfMovement.NORTH_SOUTH)) {

           DefaultWeightedEdge d = new DefaultWeightedEdge();
           this.lane.addEdge(grid.getElement(Point.of(end.getX(), i)), grid.getElement(Point.of(end.getX(), i - 1)), d);
           this.lane.setEdgeWeight(d, WEIGHT);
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
public Point getStart() {
    return start;
}

/**
  *  {@inheritDoc}
  */ 
public Point getEnd() {
    return end;
}

}




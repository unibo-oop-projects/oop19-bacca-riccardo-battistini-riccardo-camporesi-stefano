package model.entities;

import model.Cell;
import model.Grid.Grid;


public abstract class NWayRoad implements Road {
    private Grid<Cell> grid;
 
    public NWayRoad(final Grid<Cell> grid) {
      this.grid = grid;
    }

    /**
     * 
     * @return the central row of the grid
     */
    public int distanceRow() {
     int dist;
     dist = (int) Math.ceil((double) this.grid.getnRows() / (2));
     return dist;
    }

    /**
     * 
     * @return the central column of the grid
     */
    public int distanceCol() {
     int dist;
     dist = (int) Math.ceil((double) this.grid.getnColumns() / (2));
     return dist; 
    }
    

}

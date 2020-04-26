package model.environment.grid;

import model.environment.cell.CellImpl;

public interface GridFactory {

         /**
          * @param rows
          * @param cols
          * @return an empty grid with the specified size
          */
         Grid<CellImpl> create(int rows, int cols);
}

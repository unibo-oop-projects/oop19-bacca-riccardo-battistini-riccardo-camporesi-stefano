package model.environment.grid;

import model.environment.cell.Cell;

public interface GridFactory {

         /**
          * @param rows
          * @param cols
          * @return an empty grid with the specified size
          */
         Grid<Cell> createCellGrid(int rows, int cols);

         /**
          * @param rows
          * @param cols
          * @return an empty grid with the specified size
          */
         Grid<CellView> createCellViewGrid(int rows, int cols);
}

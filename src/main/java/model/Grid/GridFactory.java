package model.Grid;

import model.CellImpl;

public interface GridFactory {

         /**
          * @param rows
          * @param cols
          * @return an empty grid with the specified size
          */
         Grid<CellImpl> create(int rows, int cols);
}

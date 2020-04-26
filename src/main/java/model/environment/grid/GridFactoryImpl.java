package model.environment.grid;

import model.environment.cell.CellImpl;

public class GridFactoryImpl implements GridFactory {

        /*
         * @param rows
         * @param columns
         * @return new grid
         */
        public final Grid<CellImpl> create(final int rows, final int columns) {
                return new GridImpl<>(rows, columns);
        }

}

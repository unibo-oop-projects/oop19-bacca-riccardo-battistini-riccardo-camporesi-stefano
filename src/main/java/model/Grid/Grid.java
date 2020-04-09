package model.Grid;

import java.util.Iterator;

import model.CellImpl;

import model.Cell.Type;


public interface Grid<Cell> {

        /**
         * @return the number of rows
         */
        int getRows();

        /**
         * @return the number of columns
         */
        int getColumns();

        /**
         * @param row
         * @param column
         * @return gets the value of the corresponding cell, or null if none is defined
         */
        CellImpl getCell(int row, int column);

        /**
         * @param column
         * @param type
         * @sets all values of the column with index 'column' to 'value'
         */
        void setColumn(int column, Type type);

        /**
         * @param row
         * @param type
         * @sets all values of the row with index 'row' to 'value'
         */
        void setRow(int row, Type type);

        /**
         * @param onlyNonNull
         * @return iterates row-by-row the grid, excluding empty cells if the argument is true
         * This Iterator has been token from an older exam
         */
        Iterator<CellImpl> iterator(boolean onlyNonNull);
}

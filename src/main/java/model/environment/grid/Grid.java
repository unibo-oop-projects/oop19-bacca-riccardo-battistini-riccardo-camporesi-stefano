package model.environment.grid;

import java.util.Iterator;
import java.util.stream.Stream;

import org.apache.commons.lang3.tuple.Pair;

import model.environment.cell.CellImpl;


public interface Grid<Cell> {

        /**
         * @return the number of rows
         */
        int getnRows();

        /**
         * @return the number of columns
         */
        int getnColumns();

        /**
         * @param row
         * @param column
         * @return gets the value of the corresponding cell, or null if none is defined
         */
        CellImpl getCell(int row, int column);

        /**
         * @return a new set<Pair> composed by cells inside the grid
         */
        Stream<Pair<Integer, Integer>> getSet();

        /**
         * @param onlyNonNull
         * @return iterates row-by-row the grid, excluding empty cells if the argument is true
         * This Iterator has been token from an older exam
         */
        Iterator<CellImpl> iterator(boolean onlyNonNull);
}



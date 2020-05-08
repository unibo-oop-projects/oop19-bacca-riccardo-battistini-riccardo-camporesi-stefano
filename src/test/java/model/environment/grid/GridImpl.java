package model.environment.grid;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;
import model.environment.Point;

/**
 * 
 * @param <T>
 */
public final class GridImpl<T> implements Grid<T> {

        private Map<Point, T> genericMap = new HashMap<>();
        private int rows;
        private int columns;
 
        /**
         * 
         * @param rows
         * @param columns
         */
        public GridImpl(final int rows, final int columns) {
            this.rows = rows;
            this.columns = columns;
        }

        /**
         * @return number of rows in this grid
         */
        public int getNumberRows() {
                return this.rows;
        }

        /**
         * @return number of columns in this grid
         */
        public int getNumberColumns() {
                return this.columns;
        }

        /**
         * @return a stream of genericMap keySet
         */
        public Stream<Point> getKeyStream() {
            return genericMap.keySet().stream();
        }

        /**
         * @return a generic stream for genericMap values
         */
        public Stream<T> getValueStream() {
            return genericMap.values().stream();
        }

        /**
         * @return the element in the genericMap at the specified position
         * @param pos
         */
        public T getElement(final Point pos) {
            return genericMap.get(pos);
        }

        /**
         * @return the genericMap
         */
        public Map<Point, T> getGenericMap() {
            return genericMap;
        }

        /**
         * @param genericMap the genericMap to set
         */
        public void setGenericMap(final Map<Point, T> genericMap) {
            this.genericMap = genericMap;
        }

        @Override
        public void setColumn(final int column, final T value) {
                for (int row = 0; row < this.rows; row++) {
                        this.genericMap.put(Point.of(row, column), value);
                }
        }

        @Override
        public void setRow(final int row, final T value) {
                for (int column = 0; column < this.columns; column++) {
                        this.genericMap.put(Point.of(row, column), value);
                }
        }


}

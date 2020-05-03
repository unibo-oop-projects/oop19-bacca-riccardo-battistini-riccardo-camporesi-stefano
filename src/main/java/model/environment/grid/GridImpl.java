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

        public int getNumberRows() {
                return this.rows;
        }

        public int getNumberColumns() {
                return this.columns;
        }

        public Stream<Point> getKeyStream() {
            return genericMap.keySet().stream();
        }

        public Stream<T> getValueStream() {
            return genericMap.values().stream();
        }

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


}

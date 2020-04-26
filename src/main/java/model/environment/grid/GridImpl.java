package model.environment.grid;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;

import org.apache.commons.lang3.tuple.Pair;


public final class GridImpl<T> implements Grid<T> {

        private Map<Pair<Integer, Integer>, T> genericMap = new HashMap<>();
        private int rows;
        private int columns;
 
        public GridImpl(final int rows, final int columns) {
            this.rows = rows;
            this.columns = columns;
        }

        public int getnRows() {
                return this.rows;
        }

        public int getnColumns() {
                return this.columns;
        }

        public Stream<Pair<Integer, Integer>> getKeyStream() {
            return genericMap.keySet().stream();
        }

        public Stream<T> getValueStream() {
            return genericMap.values().stream();
        }

        public T getElement(final Pair<Integer, Integer> pos) {
            return genericMap.get(pos);
        }

        /**
         * @return the genericMap
         */
        public Map<Pair<Integer, Integer>, T> getGenericMap() {
            return genericMap;
        }

        /**
         * @param genericMap the genericMap to set
         */
        public void setGenericMap(final Map<Pair<Integer, Integer>, T> genericMap) {
            this.genericMap = genericMap;
        }


}

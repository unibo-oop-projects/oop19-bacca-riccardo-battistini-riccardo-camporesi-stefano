package model.environment.grid;

import java.util.Map;
import java.util.stream.Stream;

import org.apache.commons.lang3.tuple.Pair;


public interface Grid<T> {

        /**
         * @return the number of rows
         */
        int getnRows();

        /**
         * @return the number of columns
         */
        int getnColumns();

        /**
         * @return a new stream composed by the keys of the genericMap
         */
        Stream<Pair<Integer, Integer>> getKeyStream();

        /**
         * @return a stream composed by the values of the genericMap
         */
        Stream<T> getValueStream();

        T getElement(Pair<Integer, Integer> pos);

        void setGenericMap(Map<Pair<Integer, Integer>, T> genericMap);

        Map<Pair<Integer, Integer>, T> getGenericMap();

}



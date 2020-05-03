package model.environment.grid;

import java.util.Map;
import java.util.stream.Stream;

import model.environment.Point;

/**
 * 
 * @param <T>
 */
public interface Grid<T> {

        /**
         * @return the number of rows
         */
        int getNumberRows();

        /**
         * @return the number of columns
         */
        int getNumberColumns();

        /**
         * @return a new stream composed by the keys of the genericMap
         */
        Stream<Point> getKeyStream();

        /**
         * @return a stream composed by the values of the genericMap
         */
        Stream<T> getValueStream();

        /**
         * 
         * @param pos
         * @return
         */
        T getElement(Point pos);

        /**
         * 
         * @param genericMap
         */
        void setGenericMap(Map<Point, T> genericMap);

        /**
         * 
         * @return
         */
        Map<Point, T> getGenericMap();

}



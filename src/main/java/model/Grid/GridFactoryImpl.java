package model.Grid;

public class GridFactoryImpl implements GridFactory {

        /*
         * @param rows
         * @param columns
         * @return new grid
         */
        public final <X> Grid<X> create(final int rows, final int columns) {
                return new GridImpl<>(rows, columns);
        }

}

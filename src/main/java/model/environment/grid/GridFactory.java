package model.environment.grid;

public interface GridFactory {

    /**
     * 
     * @param <T>
     * @param rows
     * @param columns
     * @return new empty grid.
     */
    <T> Grid<T> create(int rows, int columns);

}

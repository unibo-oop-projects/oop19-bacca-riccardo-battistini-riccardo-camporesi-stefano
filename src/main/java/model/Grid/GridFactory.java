package model.Grid;

public interface GridFactory {

         /**
          * @param <E>
          * @param rows
          * @param cols
          * @return an empty grid with the specified size
          */
         <E> Grid<E> create(int rows, int cols);
}

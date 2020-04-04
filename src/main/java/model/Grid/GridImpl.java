package model.Grid;


import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.stream.IntStream;
import org.apache.commons.lang3.tuple.Pair;

import model.Cell.Type;
import model.CellImpl;


public class GridImpl<X> implements Grid<X> {

        private Map<Pair<Integer, Integer>, X> map = new HashMap<>();
        private int rows;
        private int columns;
 
        public GridImpl(final int rows, final int columns) {
                super();
                this.rows = rows;
                this.columns = columns;
        }

        public final int getRows() {
                return this.rows;
        }

        public final int getColumns() {
                return this.columns;
        }

        public final void setColumn(final int column, final X value) {
                for (int row = 0; row < this.rows; row++) {
                        this.map.put(Pair.of(row, column), value);
                }
        }

        public final void setRow(final int row, final X value) {
                for (int column = 0; column < this.columns; column++) {
                        this.map.put(Pair.of(row, column), value);
                }
        }

        public final X getValue(final int row, final int column) {
                return this.map.get(Pair.of(row, column));
        }

        public final Iterator<CellImpl> iterator(final boolean onlyNonNull) {
            return IntStream.range(0, this.rows)
                    .boxed()
                    .flatMap(r -> IntStream.range(0, this.columns).boxed().map(c -> Pair.of(r, c)))
                    .map(p -> new CellImpl(Type.SIMPLE, Pair.of(p.getLeft(), p.getRight())))
                    .filter(p -> !onlyNonNull || p.getType() != null)
                    .iterator();
        }

}

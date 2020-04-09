package model.Grid;


import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import org.apache.commons.lang3.tuple.Pair;

import com.google.common.collect.ImmutableMap;

import model.Cell.Type;
import model.CellImpl;


public class GridImpl<Cell> implements Grid<Cell> {

        private Map<Pair<Integer, Integer>, CellImpl> cellMap = new HashMap<>();
        private int rows;
        private int columns;
 
        public GridImpl(final int rows, final int columns) {
                super();
                this.rows = rows;
                this.columns = columns;
                cellMapInit();
        }

        private void cellMapInit() {
            Set<Pair<Integer, Integer>> cells = new HashSet<>();
            cells = IntStream.range(0, this.rows)
                            .boxed()
                            .flatMap(r -> IntStream.range(0, this.columns).boxed().map(c -> Pair.of(r, c)))
                            .collect(Collectors.toSet());

            for (Pair<Integer, Integer> c : cells) {
                cellMap.put(c, new CellImpl(Type.SIMPLE, c));
            }
        }

        public final int getRows() {
                return this.rows;
        }

        public final int getColumns() {
                return this.columns;
        }

        public final void setColumn(final int column, final Type type) {
                for (int row = 0; row < this.rows; row++) {
                        getCell(row, column).setType(type);
                }
        }

        public final void setRow(final int row, final Type type) {
                for (int column = 0; column < this.columns; column++) {
                        getCell(row, column).setType(type);
                }
        }

        public final CellImpl getCell(final int row, final int column) {
                return this.cellMap.get(Pair.of(row, column));
        }

        public final Iterator<CellImpl> iterator(final boolean onlyNonNull) {
            return IntStream.range(0, this.rows)
                    .boxed()
                    .flatMap(r -> IntStream.range(0, this.columns).boxed().map(c -> Pair.of(r, c)))
                    .map(p -> new CellImpl(Type.SIMPLE, Pair.of(p.getLeft(), p.getRight())))
                    .filter(p -> !onlyNonNull || p.getType() != null)
                    .iterator();
        }

        public final ImmutableMap<Pair<Integer, Integer>, CellImpl> getCellMap() {
            return ImmutableMap.copyOf(cellMap); 
        }


}

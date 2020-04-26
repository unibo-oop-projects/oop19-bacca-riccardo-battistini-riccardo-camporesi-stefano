package model.environment.grid;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import org.apache.commons.lang3.tuple.Pair;

import com.google.common.collect.ImmutableMap;

import model.environment.cell.CellImpl;
import model.environment.cell.Cell.Type;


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

        public final int getnRows() {
                return this.rows;
        }

        public final int getnColumns() {
                return this.columns;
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

        public final Stream<Pair<Integer, Integer>> getSet() {
            Set<Pair<Integer, Integer>> set = this.cellMap.keySet();
            return set.stream();
        }
}

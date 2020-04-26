package model.environment.grid;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.apache.commons.lang3.tuple.Pair;

import model.environment.cell.Cell;
import model.environment.cell.Cell.Type;
import model.environment.cell.CellImpl;

public final class GridFactoryImpl implements GridFactory {


        public Grid<Cell> createCellGrid(final int rows, final int cols) {
            Grid<Cell> grid = new GridImpl<Cell>(rows, cols);
            Set<Pair<Integer, Integer>> positions = new HashSet<>();
            positions = IntStream.range(0, rows)
                            .boxed()
                            .flatMap(r -> IntStream.range(0, cols).boxed().map(c -> Pair.of(r, c)))
                            .collect(Collectors.toSet());

            for (Pair<Integer, Integer> pos: positions) {
                grid.getGenericMap().put(pos, new CellImpl(Type.SIMPLE, pos));
            }
            return grid;
        }

        public Grid<CellView> createCellViewGrid(final int rows, final int cols) {
            Grid<CellView> grid = new GridImpl<CellView>(rows, cols);
            Set<Pair<Integer, Integer>> positions = new HashSet<>();
            positions = IntStream.range(0, rows)
                            .boxed()
                            .flatMap(r -> IntStream.range(0, cols).boxed().map(c -> Pair.of(r, c)))
                            .collect(Collectors.toSet());

            for (Pair<Integer, Integer> pos: positions) {
                grid.getGenericMap().put(pos, new CellView(pos));
            }
            return grid;
        }

}

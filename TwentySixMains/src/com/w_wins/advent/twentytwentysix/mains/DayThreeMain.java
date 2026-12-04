package com.w_wins.advent.twentytwentysix.mains;

import com.w_wins.advent.twentytwentysix.daythree.Square;
import com.w_wins.adventcommon.Coordinate;
import com.w_wins.common.CollectorUtil;
import com.w_wins.common.Functions;
import com.w_wins.common.Maps;
import com.w_wins.fixedwidth.GridConfig;
import com.w_wins.fixedwidth.SimpleGridParser;
import com.w_wins.iostream.Utf8ResourceLines;

import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class DayThreeMain {
    static void main() {
        final Set<Coordinate> coordinates = new Utf8ResourceLines(Square.class, "/input.txt").evaluate(new SimpleGridParser(GridConfig.CHAR_GRID).andThen(input -> Coordinate.coordinatesOf(input).filter(coordinate -> "#".equals(input.get(coordinate.x(), coordinate.y()))).collect(Collectors.toSet())));
        IO.println(Square.alignedSquaresIn(coordinates).size());
        final Set<Square> part2 = Square.rotatedSquaresIn(coordinates);
        IO.println(part2.size());
        final Map<Coordinate, Long> frequency = part2.stream().flatMap(Square::trees).collect(Collectors.groupingBy(x -> x, Collectors.counting()));
        coordinates.forEach(Functions.bindRight(frequency::computeIfAbsent, _ -> 0L)::apply);
        final Map<Long, Set<Coordinate>> counts = Maps.valueToKeys(frequency);
        counts.forEach((count, set) -> IO.println(count + ": " + set.size()));
        IO.println(coordinates.size() + " total trees");
    }
}

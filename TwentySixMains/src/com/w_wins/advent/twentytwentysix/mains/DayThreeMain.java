package com.w_wins.advent.twentytwentysix.mains;

import com.w_wins.advent.twentytwentysix.daythree.Square;
import com.w_wins.adventcommon.Coordinate;
import com.w_wins.fixedwidth.GridConfig;
import com.w_wins.fixedwidth.SimpleGridParser;
import com.w_wins.iostream.Utf8ResourceLines;

import java.util.Set;
import java.util.stream.Collectors;

public class DayThreeMain {
    static void main() {
        final Set<Coordinate> coordinates = new Utf8ResourceLines(Square.class, "/input.txt").evaluate(new SimpleGridParser(GridConfig.CHAR_GRID).andThen(input -> Coordinate.coordinatesOf(input).filter(coordinate -> "#".equals(input.get(coordinate.x(), coordinate.y()))).collect(Collectors.toSet())));
        IO.println(Square.alignedSquaresIn(coordinates).size());
        final Set<Square> part2 = Square.rotatedSquaresIn(coordinates);
        IO.println(part2.size());
    }
}

package com.w_wins.advent.twentytwentysix.mains;

import com.w_wins.advent.twentytwentysix.daythree.Square;
import com.w_wins.fixedwidth.Grid;
import com.w_wins.fixedwidth.GridConfig;
import com.w_wins.fixedwidth.SimpleGridParser;
import com.w_wins.iostream.Utf8ResourceLines;

public class DayThreeMain {
    static void main() {
        final Grid<String> input = new Utf8ResourceLines(Square.class, "/input.txt").evaluate(new SimpleGridParser(GridConfig.CHAR_GRID));
        IO.println(Square.alignedIn(input).size());
        IO.println(Square.rotatedIn(input));
    }
}

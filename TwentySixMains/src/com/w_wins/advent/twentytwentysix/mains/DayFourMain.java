package com.w_wins.advent.twentytwentysix.mains;

import com.w_wins.advent.twentytwentysix.dayfour.Printer;
import com.w_wins.adventcommon.AdventTwoPartEvaluator;
import com.w_wins.iostream.Utf8ResourceLines;

import java.util.stream.Collectors;

public class DayFourMain {
    static void main() {
        IO.println(new Utf8ResourceLines(Printer.class, "/input.txt").evaluate(new AdventTwoPartEvaluator(lines -> lines.mapToInt(Printer::fromSpec).sum(), lines -> Printer.fromSpec(lines.collect(Collectors.joining())))));
        // 7479 wrong
    }
}

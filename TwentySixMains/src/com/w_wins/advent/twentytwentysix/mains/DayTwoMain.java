package com.w_wins.advent.twentytwentysix.mains;

import com.w_wins.advent.twentytwentysix.daytwo.Two;
import com.w_wins.common.Strings;
import com.w_wins.iostream.Utf8ResourceLines;

import java.util.Comparator;
import java.util.function.IntBinaryOperator;
import java.util.stream.Collectors;

public class DayTwoMain {
    static void main() {
        final String colors = "roygbv";
        final String input = new Utf8ResourceLines(Two.class, "/input.txt").getLines().collect(Collectors.joining());
        final int l = colors.length();
        final IntBinaryOperator travelReduction = (a, b) -> a - a % l + (b > a % l ? 0 : l) + b;
        IO.println(Strings.characters(input).mapToInt(colors::indexOf)
                .reduce(0, travelReduction));
        IO.println(Strings.characters(input).map(colors::indexOf)
                .sorted(Comparator.comparingInt(i -> (l - i) % l)).mapToInt(x -> x)
                .reduce(0, travelReduction));
    }
}

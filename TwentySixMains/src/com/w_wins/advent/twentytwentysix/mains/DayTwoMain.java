package com.w_wins.advent.twentytwentysix.mains;

import com.w_wins.advent.twentytwentysix.daytwo.Two;
import com.w_wins.common.Strings;
import com.w_wins.iostream.Utf8ResourceLines;

import java.util.Comparator;
import java.util.List;
import java.util.function.BinaryOperator;
import java.util.stream.Collectors;

public class DayTwoMain {
    static void main() {
        final String colors = "roygbv";
        final List<Integer> input = Strings.characters(new Utf8ResourceLines(Two.class, "/input.txt").getLines().collect(Collectors.joining())).map(colors::indexOf).toList();
        final int l = colors.length();
        final BinaryOperator<Integer> travelReduction = (a, b) -> a - a % l + (b > a % l ? 0 : l) + b;
        IO.println(input.stream().reduce(0, travelReduction));
        IO.println(input.stream().sorted(Comparator.comparingInt(i -> (l - i) % l)).reduce(0, travelReduction));
    }
}

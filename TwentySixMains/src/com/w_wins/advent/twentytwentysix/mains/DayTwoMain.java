package com.w_wins.advent.twentytwentysix.mains;

import com.w_wins.advent.twentytwentysix.daytwo.Two;
import com.w_wins.common.Strings;
import com.w_wins.iostream.Utf8ResourceLines;

import java.util.Arrays;
import java.util.Comparator;
import java.util.function.IntBinaryOperator;
import java.util.stream.Collectors;

public class DayTwoMain {
    static void main() {
        final String colors = "roygbv";
        final int[] input = Strings.characters(new Utf8ResourceLines(Two.class, "/input.txt").getLines().collect(Collectors.joining())).mapToInt(colors::indexOf).toArray();
        final int l = colors.length();
        final IntBinaryOperator travelReduction = (a, b) -> a - a % l + (b > a % l ? 0 : l) + b;
        IO.println(Arrays.stream(input)
                .reduce(0, travelReduction));
        IO.println(Arrays.stream(input)
                .boxed().sorted(Comparator.comparingInt(i -> (l - i) % l)).mapToInt(x -> x)
                .reduce(0, travelReduction));
    }
}

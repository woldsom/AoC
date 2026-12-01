package com.w_wins.advent.twentytwentysix.mains;

import com.w_wins.advent.twentytwentysix.dayone.One;
import com.w_wins.common.CollectorUtil;
import com.w_wins.iostream.Utf8ResourceLines;

import java.util.Map;

public class DayOneMain {
    static void main() {
        final Map<Integer, Long> frequencies = new Utf8ResourceLines(One.class, "/input.txt").getLines().map(Integer::parseInt).collect(CollectorUtil.frequency());
        IO.println(frequencies.entrySet().stream().sorted(Map.Entry.<Integer, Long>comparingByValue().reversed()).limit(3).mapToInt(Map.Entry::getKey).reduce(Math::multiplyExact));
        IO.println(frequencies.entrySet().stream().sorted(Map.Entry.comparingByValue()).limit(3).mapToInt(Map.Entry::getKey).reduce(Math::multiplyExact));
    }
}

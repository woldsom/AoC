package com.w_wins.advent.twentytwentysix.mains;

import com.w_wins.advent.twentytwentysix.dayone.One;
import com.w_wins.common.CollectorUtil;
import com.w_wins.iostream.Utf8ResourceLines;

import java.util.Comparator;
import java.util.Map;
import java.util.Set;

public class DayOneMain {
    static void main() {
        final Set<Map.Entry<Integer, Long>> frequencies = new Utf8ResourceLines(One.class, "/input.txt")
                .getLines().map(Integer::parseInt).collect(CollectorUtil.frequency()).entrySet();
        final Comparator<Map.Entry<Integer, Long>> byFrequency = Map.Entry.comparingByValue();
        IO.println(multiplyFirstThreeAccordingTo(frequencies, byFrequency.reversed()));
        IO.println(multiplyFirstThreeAccordingTo(frequencies, byFrequency));
    }

    private static int multiplyFirstThreeAccordingTo(final Set<Map.Entry<Integer, Long>> frequencies, final Comparator<Map.Entry<Integer, Long>> largest) {
        return frequencies.stream().sorted(largest).limit(3).mapToInt(Map.Entry::getKey).reduce(Math::multiplyExact).orElseThrow();
    }
}

package com.w_wins.advent.twentytwentysix.mains;

import com.w_wins.advent.twentytwentysix.dayfive.Calculator;
import com.w_wins.iostream.Utf8ResourceLines;

public class DayFiveMain {
    static void main() {
        final Calculator calculator = new Utf8ResourceLines(Calculator.class, "/input.txt").evaluate(Calculator::fromLines);
        IO.println(calculator.reachableIn(3).stream().reduce(Math::addExact));
        IO.println(calculator.reachable().stream().reduce(Math::addExact));
    }
}

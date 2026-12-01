package com.w_wins.advent.twentytwentysix.mains;

import com.w_wins.advent.twentytwentysix.dayone.One;
import com.w_wins.iostream.Utf8ResourceLines;

public class DayOneMain {
    static void main() {
        IO.println(new Utf8ResourceLines(One.class, "/test_zero.txt").evaluate(One::parse));
    }
}

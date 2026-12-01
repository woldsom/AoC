package com.w_wins.advent.twentytwentysix.dayone;

import java.util.stream.Collectors;
import java.util.stream.Stream;

public record One(String value) {
    public static One parse(Stream<String> stringStream) {
        return new One(stringStream.collect(Collectors.joining("|")));
    }
}

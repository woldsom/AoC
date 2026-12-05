package com.w_wins.advent.twentytwentysix.dayfive;

import com.w_wins.common.IntFunctions;
import com.w_wins.common.Streams;
import com.w_wins.parsing.IntUnaryOperatorParser;

import java.util.Arrays;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.IntUnaryOperator;

public enum KeyType {
    BACKSPACE(IntUnaryOperatorParser.parse("[bksp]", (int existing) -> existing / 10)),
    OCTALIZE(IntUnaryOperatorParser.parse("[oct]", (int existing) -> Integer.parseInt(Integer.toOctalString(existing)))),
    REPLACE(IntUnaryOperatorParser.parse("[%->%]", (String from, String to) -> (int existing) -> Integer.parseInt(Integer.toString(existing).replace(from, to)))),
    DIVIDE(IntUnaryOperatorParser.parse("[/%]", IntFunctions.reverseCurry(Math::divideExact))),
    MULTIPLY(IntUnaryOperatorParser.parse("[*%]", IntFunctions.curry(Math::multiplyExact))),
    APPEND(IntUnaryOperatorParser.parse("[%]", (int digit) -> (int existing) -> existing * 10 + digit));

    private final Function<String, Optional<IntUnaryOperator>> operate;

    KeyType(final Function<String, Optional<IntUnaryOperator>> operate) {
        this.operate = operate;
    }

    public static IntUnaryOperator operatorFromSpec(final String spec) {
        try {
            return Streams.present(Arrays.stream(KeyType.values()).map(type -> type.operate.apply(spec))).findFirst().orElseThrow(() -> new IllegalArgumentException("Error in " + spec));
        } catch (final IllegalArgumentException iae) {
            return MULTIPLY.operate.apply(spec).orElseThrow(() -> new IllegalStateException("Not found " + spec + " in " + MULTIPLY.operate));
        }
    }
}

package com.w_wins.advent.twentytwentysix.dayfive;

import com.w_wins.common.IntFunctions;
import com.w_wins.common.Streams;
import com.w_wins.parsing.IntUnaryOperatorParser;

import java.util.Arrays;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.IntUnaryOperator;

public enum ButtonType {
    BACKSPACE(IntUnaryOperatorParser.parser("[bksp]", (int existing) -> existing / 10)),
    OCTALIZE(IntUnaryOperatorParser.parser("[oct]", (int existing) -> Integer.parseInt(Integer.toOctalString(existing)))),
    REPLACE(IntUnaryOperatorParser.parser("[%->%]", (String from, String to) -> (int existing) -> Integer.parseInt(Integer.toString(existing).replace(from, to)))),
    DIVIDE(IntUnaryOperatorParser.parser("[/%]", IntFunctions.reverseCurry(Math::divideExact))),
    MULTIPLY(IntUnaryOperatorParser.parser("[*%]", IntFunctions.curry(Math::multiplyExact))),
    APPEND(IntUnaryOperatorParser.parser("[%]", (int digit) -> (int existing) -> existing * 10 + digit));

    private final Function<String, Optional<IntUnaryOperator>> parser;

    ButtonType(final Function<String, Optional<IntUnaryOperator>> parser) {
        this.parser = parser;
    }

    public static IntUnaryOperator operatorFromSpec(final String button) {
        try {
            return Streams.present(Arrays.stream(ButtonType.values()).map(type -> type.parser.apply(button))).findFirst().orElseThrow(() -> new IllegalArgumentException("Error in " + button));
        } catch (final IllegalArgumentException iae) {
            return MULTIPLY.parser.apply(button).orElseThrow(() -> new IllegalStateException("Not found " + button + " in " + MULTIPLY.parser));
        }
    }
}

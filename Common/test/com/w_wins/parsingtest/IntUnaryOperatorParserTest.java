package com.w_wins.parsingtest;

import com.w_wins.parsing.IntUnaryOperatorParser;
import org.junit.jupiter.api.Test;

import java.util.Optional;
import java.util.function.Function;
import java.util.function.IntUnaryOperator;

import static org.junit.jupiter.api.Assertions.assertEquals;

class IntUnaryOperatorParserTest {

    @Test
    void parser() {
        final Function<String, Optional<IntUnaryOperator>> underTest = IntUnaryOperatorParser.parse("fish", _ -> 5);
        assertEquals(Optional.empty(), underTest.apply("5"));
        assertEquals(Optional.of(5), underTest.apply("fish").map(p -> p.applyAsInt(13)));
    }

    @Test
    void parser() {
        final Function<String, Optional<IntUnaryOperator>> underTest = IntUnaryOperatorParser.parse(">%<", y -> x -> x * y);
        assertEquals(Optional.empty(), underTest.apply("fish"));
        assertEquals(Optional.empty(), underTest.apply(">5*5<"));
        assertEquals(Optional.of(14), underTest.apply(">7<").map(p -> p.applyAsInt(2)));
    }

    @Test
    void parser() {
        final Function<String, Optional<IntUnaryOperator>> underTest = IntUnaryOperatorParser.parser("'%^%'", (int a, int b) -> (int _) -> Math.powExact(a, b));
        assertEquals(Optional.empty(), underTest.apply("2^2"));
        assertEquals(Optional.empty(), underTest.apply("'2^2^3'"));
        assertEquals(Optional.of(4), underTest.apply("'2^2'").map(x->x.applyAsInt(13)));
    }
}
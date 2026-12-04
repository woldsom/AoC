package com.w_wins.advent.twentytwentysix.dayfour;

import com.w_wins.common.Strings;
import org.junit.jupiter.api.Test;

import java.util.random.RandomGenerator;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PrinterTest {

    @Test
    void simple() {
        assertEquals(3, Printer.fromSpec("abc"));
    }

    @Test
    void fromSpec() {
        final RandomGenerator random = RandomGenerator.getDefault();
        IntStream.range(0, 1000).forEach(_ -> {
            final int size = random.nextInt(1, 10);
            final int repeats = random.nextInt(1, 5);
            final String segment = IntStream.range(0, size).map(x -> 'a' + x).mapToObj(Character::toString).collect(Collectors.joining());
            final String full = segment.repeat(repeats);
            final double density = random.nextDouble();
            final String problem = Strings.characters(full).map(c -> random.nextDouble() > density ? '?' : c).map(Object::toString).collect(Collectors.joining());
            final int value = Printer.fromSpec(problem);
            assertTrue(segment.length() >= value, "problem " + problem + " should give " + segment + " but gave "+value);
        });
    }
}
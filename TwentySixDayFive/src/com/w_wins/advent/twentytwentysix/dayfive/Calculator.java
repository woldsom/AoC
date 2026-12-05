package com.w_wins.advent.twentytwentysix.dayfive;

import com.w_wins.common.Strings;

import java.util.HashSet;
import java.util.Set;
import java.util.function.LongUnaryOperator;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public record Calculator(Set<LongUnaryOperator> operators) {
    public static Calculator fromLines(final Stream<String> lines) {
        return new Calculator(lines.flatMap(line -> Strings.split(line, " ")).map(spec -> spec.substring(1, spec.length() - 1)).map(line -> {
            final KeyType operator = KeyType.parse(line);
            IO.println(line + "->" + operator);
            return operator.parseSpec(line);
        }).collect(Collectors.toSet()));
    }

    private static long restrictDigits(long number) {
        return number > 9999 ? 0 : number;
    }

    public Set<Long> reachableIn(int presses) {
        final Set<Long> reachable = new HashSet<>();
        reachable.add(0L);
        IntStream.range(0, presses).forEach(_ -> reachable.addAll(reachable.stream().flatMap(operand -> this.operators().stream().map(operator -> operator.applyAsLong(operand))).collect(Collectors.toSet())));
        return reachable;
    }

    public Set<Long> reachable() {
        final Set<Long> reachable = new HashSet<>();
        reachable.add(0L);
        int previous;
        do {
            previous = reachable.size();
            reachable.addAll(reachable.stream().flatMap(operand -> this.operators().stream().map(operator -> operator.applyAsLong(operand))).map(Calculator::restrictDigits).collect(Collectors.toSet()));
        } while (reachable.size() > previous);
        return reachable;
    }
}

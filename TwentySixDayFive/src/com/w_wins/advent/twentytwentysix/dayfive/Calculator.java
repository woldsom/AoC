package com.w_wins.advent.twentytwentysix.dayfive;

import com.w_wins.common.Strings;

import java.util.HashSet;
import java.util.Set;
import java.util.function.IntUnaryOperator;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public record Calculator(Set<IntUnaryOperator> operators) {
    public static Calculator fromLines(final Stream<String> lines) {
        return new Calculator(lines.flatMap(line -> Strings.split(line, " ")).map(ButtonType::operatorFromSpec).collect(Collectors.toSet()));
    }

    private static int restrictDigits(final int number) {
        return number > 9999 ? 0 : number;
    }

    public Set<Integer> reachableIn(final int presses) {
        final Set<Integer> reachable = new HashSet<>();
        reachable.add(0);
        IntStream.range(0, presses).forEach(_ -> reachable.addAll(reachable.stream().flatMap(operand -> this.operators().stream().map(operator -> operator.applyAsInt(operand))).collect(Collectors.toSet())));
        return reachable;
    }

    public Set<Integer> reachable() {
        final Set<Integer> reachable = new HashSet<>();
        reachable.add(0);
        int previous;
        do {
            previous = reachable.size();
            reachable.addAll(reachable.stream().flatMap(operand -> this.operators().stream().map(operator -> operator.applyAsInt(operand))).map(Calculator::restrictDigits).collect(Collectors.toSet()));
        } while (reachable.size() > previous);
        return reachable;
    }
}

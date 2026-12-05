package com.w_wins.parsing;

import com.w_wins.common.BiIntFunction;
import com.w_wins.common.Strings;

import java.util.List;
import java.util.Optional;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.IntUnaryOperator;
import java.util.function.Supplier;

public class IntUnaryOperatorParser {
    public static Function<String, Optional<IntUnaryOperator>> parser(final String pattern, final IntUnaryOperator operator) {
        if (pattern.contains("%")) {
            throw new IllegalArgumentException("Pattern cannot have % when it's constant");
        }
        return text -> text.equals(pattern) ? Optional.of(operator) : Optional.empty();
    }

    public static Function<String, Optional<IntUnaryOperator>> parser(final String pattern, final IntFunction<IntUnaryOperator> operator) {
        final List<String> parts = Strings.split(pattern, "%").toList();
        if (parts.size() != 2) {
            throw new IllegalArgumentException("Pattern must have a single %");
        }
        return text -> safeParse(() -> extract(text, parts.getFirst(), parts.getLast()).map(Integer::parseInt).map(operator::apply));
    }

    private static Optional<String> extract(final String text, final String start, final String end) {
        return text.startsWith(start) && text.endsWith(end) ? Optional.of(text.substring(start.length(), text.length() - end.length())) : Optional.empty();
    }

    public static Function<String, Optional<IntUnaryOperator>> parser(final String pattern, final BiIntFunction<IntUnaryOperator> operator) {
        final List<String> parts = Strings.split(pattern, "%").toList();
        if (parts.size() != 3) {
            throw new IllegalArgumentException("Pattern must have two % for the arguments");
        }
        return text -> extract(text, parts.getFirst(), parts.getLast()).<Optional<IntUnaryOperator>>map(inner -> {
            final List<String> innerParts = Strings.split(inner, parts.get(1)).toList();
            if (innerParts.size() != 2) {
                return Optional.empty();
            }
            return safeParse(() -> Optional.of(operator.apply(Integer.parseInt(innerParts.getFirst()), Integer.parseInt(innerParts.getLast()))));
        }).orElse(Optional.empty());
    }

    public static Function<String, Optional<IntUnaryOperator>> parser(final String pattern, final BiFunction<String, String, IntUnaryOperator> operator) {
        final List<String> parts = Strings.split(pattern, "%").toList();
        if (parts.size() != 3) {
            throw new IllegalArgumentException("Pattern must have two % for the arguments");
        }
        return text -> extract(text, parts.getFirst(), parts.getLast()).<Optional<IntUnaryOperator>>map(inner -> {
            final List<String> innerParts = Strings.split(inner, parts.get(1)).toList();
            if (innerParts.size() != 2) {
                return Optional.empty();
            }
            return safeParse(() -> Optional.of(operator.apply(innerParts.getFirst(), innerParts.getLast())));
        }).orElse(Optional.empty());
    }

    private static Optional<IntUnaryOperator> safeParse(final Supplier<Optional<IntUnaryOperator>> supplier) {
        try {
            return supplier.get();
        } catch (final NumberFormatException nfe) {
            return Optional.empty();
        }
    }
}

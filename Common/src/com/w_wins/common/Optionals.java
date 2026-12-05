package com.w_wins.common;

import java.util.Optional;
import java.util.OptionalInt;
import java.util.OptionalLong;
import java.util.function.IntFunction;
import java.util.function.IntUnaryOperator;
import java.util.function.LongUnaryOperator;

public class Optionals {
    public static OptionalInt asInt(final Optional<Integer> value) {
        return value.map(OptionalInt::of).orElse(OptionalInt.empty());
    }

    public static OptionalInt mapAsInt(final Optional<Integer> value, final IntUnaryOperator operator) {
        return value.map(integer -> OptionalInt.of(operator.applyAsInt(integer))).orElseGet(OptionalInt::empty);
    }

    public static OptionalLong asLong(final Optional<Long> value) {
        return value.map(OptionalLong::of).orElse(OptionalLong.empty());
    }
    public static OptionalLong mapAsLong(final Optional<Long> value, final LongUnaryOperator operator) {
        return value.map(integer -> OptionalLong.of(operator.applyAsLong(integer))).orElseGet(OptionalLong::empty);
    }
}

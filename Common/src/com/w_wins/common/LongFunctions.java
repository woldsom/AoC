package com.w_wins.common;

import java.util.function.LongBinaryOperator;
import java.util.function.LongFunction;
import java.util.function.LongUnaryOperator;

public class LongFunctions {
    public static LongFunction<LongUnaryOperator> curry(final LongBinaryOperator operator) {
        return a -> b -> operator.applyAsLong(a, b);
    }

    public static LongFunction<LongUnaryOperator> reverseCurry(final LongBinaryOperator operator) {
        return a -> b -> operator.applyAsLong(b, a);
    }
}

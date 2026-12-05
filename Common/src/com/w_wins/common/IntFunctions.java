package com.w_wins.common;

import java.util.function.IntBinaryOperator;
import java.util.function.IntFunction;
import java.util.function.IntUnaryOperator;

public class IntFunctions {

    public static IntFunction<IntUnaryOperator> curry(final IntBinaryOperator operator) {
        return a -> b -> operator.applyAsInt(a, b);
    }

    public static IntFunction<IntUnaryOperator> reverseCurry(final IntBinaryOperator operator) {
        return a -> b -> operator.applyAsInt(b, a);
    }
}

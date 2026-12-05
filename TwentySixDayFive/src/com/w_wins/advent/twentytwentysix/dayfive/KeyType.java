package com.w_wins.advent.twentytwentysix.dayfive;

import com.w_wins.common.CollectorUtil;
import com.w_wins.common.Streams;
import com.w_wins.common.Strings;

import java.util.Arrays;
import java.util.function.Function;
import java.util.function.LongUnaryOperator;

public enum KeyType {
    BACKSPACE("bksp", _ -> x -> x / 10),
    OCTALIZE("oct", _ -> x -> Long.parseLong(Long.toOctalString(x))),
    REPLACE("->", spec -> Streams.pairStream(Strings.split(spec, "->"), (a, b) -> ((LongUnaryOperator) x -> Long.parseLong(Long.toString(x).replace(a.charAt(0), b.charAt(0))))).collect(CollectorUtil.singleton())),
    DIVIDE("/", spec -> x -> Math.divideExact(x, Long.parseLong(spec.substring(1)))),
    MULTIPLY("*", spec -> x -> Math.multiplyExact(x, Long.parseLong(spec.substring(1)))),
    APPEND("", spec -> x -> Long.parseLong(x + spec));

    private final String indicator;
    private final Function<String, LongUnaryOperator> operate;

    KeyType(final String indicator, final Function<String, LongUnaryOperator> operate) {
        this.indicator = indicator;
        this.operate = operate;
    }

    public static KeyType parse(final String spec) {
        return Arrays.stream(KeyType.values()).filter(candidate -> spec.contains(candidate.indicator)).findFirst().orElseThrow();
    }

    public static LongUnaryOperator operatorFromSpec(final String spec) {
        return parse(spec).operate.apply(spec);
    }

    public LongUnaryOperator parseSpec(final String spec) {
        return operate.apply(spec);
    }
}

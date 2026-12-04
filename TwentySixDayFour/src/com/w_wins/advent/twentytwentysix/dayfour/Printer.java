package com.w_wins.advent.twentytwentysix.dayfour;

import com.w_wins.common.CollectorUtil;
import com.w_wins.common.Functions;
import com.w_wins.common.Streams;
import com.w_wins.common.Strings;

import java.util.HashSet;
import java.util.OptionalInt;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Printer {
    public static int fromSpec(final String spec) {
        final OptionalInt result = IntStream.rangeClosed(1, spec.length()).filter(length -> Streams.asMap(Strings.characters(spec)).map(Functions.<Integer, Integer, Character>onKey(x -> x % length))
                //.peek(x->IO.println("After modulus:"+x))
                .collect(CollectorUtil.toMap(Collectors.toSet())).entrySet().stream().allMatch(e -> Printer.ok(e.getValue()))).findFirst();
        //IO.println(spec + " yields " + result);
        return result.orElse(1);
    }

    private static boolean ok(final Set<Character> asOne) {
        final Set<Character> requirements = new HashSet<>(asOne);
        requirements.remove('?');
        //IO.println("Requirements for "+asOne+" is "+requirements);
        return requirements.size() < 2;
    }
}

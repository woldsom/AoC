package com.w_wins.advent.twentytwentysix.daythree;

import com.w_wins.adventcommon.Coordinate;
import com.w_wins.common.CollectionUtil;

import java.util.List;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public record Square(Coordinate top, Coordinate nextClockwise) {

    public static Set<Square> alignedSquaresIn(final Set<Coordinate> coordinates) {
        final SortedMap<Integer, List<Coordinate>> byX = new TreeMap<>(coordinates.stream().collect(Collectors.groupingBy(Coordinate::x)));
        return byX.entrySet().stream().flatMap(leftEntry -> byX.tailMap(leftEntry.getKey() + 1).entrySet().stream().flatMap(rightEntry -> {
            final Set<Integer> sharedY = CollectionUtil.intersection(leftEntry.getValue().stream().map(Coordinate::y).collect(Collectors.toSet()), rightEntry.getValue().stream().map(Coordinate::y).collect(Collectors.toSet()));
            return sharedY.stream().filter(topY -> sharedY.contains(topY + rightEntry.getKey() - leftEntry.getKey())).map(topY -> new Square(new Coordinate(leftEntry.getKey(), topY), new Coordinate(rightEntry.getKey(), topY)));
        })).collect(Collectors.toSet());
    }

    public static Set<Square> rotatedSquaresIn(final Set<Coordinate> coordinates) {
        final SortedSet<Coordinate> sorted = new TreeSet<>(Coordinate.Y_FIRST_COMPARATOR);
        sorted.addAll(coordinates);
        return sorted.stream().flatMap(tree -> sorted.headSet(tree).stream().filter(otherThree -> otherThree.x() < tree.x()).map(otherTree -> new Square(otherTree, tree))).filter(squareCandidate -> (coordinates.contains(squareCandidate.third()) && coordinates.contains(squareCandidate.fourth()))).collect(Collectors.toSet());
    }

    public Coordinate third() {
        return nextClockwise().minus(top()).clockwise().plus(nextClockwise());
    }

    public Coordinate fourth() {
        return nextClockwise().minus(top()).clockwise().plus(top());
    }

    public Stream<Coordinate> trees() {
        return Stream.of(top(),nextClockwise(),third(),fourth());
    }
}

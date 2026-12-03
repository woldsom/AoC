package com.w_wins.advent.twentytwentysix.daythree;

import com.w_wins.adventcommon.Coordinate;
import com.w_wins.common.CollectionUtil;
import com.w_wins.fixedwidth.Grid;
import com.w_wins.fixedwidth.ListOfListsGrid;

import java.util.List;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public record Square(Coordinate top, Coordinate bottom) {

    public static Set<Square> alignedSquaresIn(final Set<Coordinate> coordinates) {
        final SortedMap<Integer, List<Coordinate>> byX = new TreeMap<>(coordinates.stream().collect(Collectors.groupingBy(Coordinate::x)));
        return byX.entrySet().stream().flatMap(leftEntry -> byX.tailMap(leftEntry.getKey() + 1).entrySet().stream().flatMap(rightEntry -> {
            final Set<Integer> sharedY = CollectionUtil.intersection(leftEntry.getValue().stream().map(Coordinate::y).collect(Collectors.toSet()), rightEntry.getValue().stream().map(Coordinate::y).collect(Collectors.toSet()));
            return sharedY.stream().filter(topY -> sharedY.contains(topY + rightEntry.getKey() - leftEntry.getKey())).map(topY -> new Square(new Coordinate(leftEntry.getKey(), topY), new Coordinate(rightEntry.getKey(), topY + rightEntry.getKey() - leftEntry.getKey())));
        })).collect(Collectors.toSet());
    }

    public static long rotatedIn(final Grid<String> input) {
        final Predicate<Coordinate> bounds = Coordinate.boundsOf(input);
        final Set<Coordinate> coordinates = Coordinate.coordinatesOf(input).filter(coordinate -> "#".equals(input.get(coordinate.x(), coordinate.y()))).collect(Collectors.toSet());
        final int ySize = input.getRowCount();
        final int xSize = input.getColumnCount();
        final Set<Coordinate> sides = IntStream.rangeClosed(-ySize, ySize).boxed().flatMap(y -> IntStream.rangeClosed(-xSize, xSize).mapToObj(x -> new Coordinate(x, y))).collect(Collectors.toSet());
        final AtomicInteger progress = new AtomicInteger();
        return sides.stream().mapToLong(side -> {
            IO.println(progress.incrementAndGet() + " of " + sides.size());
            final Grid<AtomicInteger> hough = new ListOfListsGrid<>(IntStream.range(0, input.getRowCount() * 2).mapToObj(y -> IntStream.range(0, input.getColumnCount() * 2).mapToObj(x -> new AtomicInteger()).toList()).toList());
            final Predicate<Coordinate> houghBounds = Coordinate.boundsOf(hough);
            coordinates.forEach(coordinate -> {
                Coordinate rotate = side;
                do {
                    final Coordinate at = coordinate.times(2).plus(rotate);
                    if (houghBounds.test(at)) {
                        hough.get(at.x(), at.y()).incrementAndGet();
                    }
                    rotate = rotate.clockwise();
                } while (!rotate.equals(side));
            });
            return Coordinate.coordinatesOf(hough).filter(c -> hough.get(c.x(), c.y()).get() == 4).count();
        }).sum() / 4;
    }

    public static long rotatedSquaresIn(final Set<Coordinate> coordinates) {
        final SortedSet<Coordinate> sorted = new TreeSet<>(Coordinate.Y_FIRST_COMPARATOR);
        sorted.addAll(coordinates);
        return 0;
    }
}

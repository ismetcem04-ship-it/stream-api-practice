package com.internship.streamapi;

import java.util.List;
import java.util.stream.IntStream;

/**
 * Provides the immutable data sets used by the Stream API examples.
 * <p>
 * This class is not meant to be instantiated; it only exposes static
 * factory methods that build the source data for the numerical and
 * alphabetical demonstrations.
 */
public final class SampleData {

    private static final int RANGE_START = 1;
    private static final int RANGE_END = 100;

    private SampleData() {
        // Utility class - prevent instantiation
    }

    /**
     * Builds the list of integers from 1 to 100 required by the assignment.
     * Demonstrates {@code IntStream.rangeClosed()} combined with
     * {@code boxed()} and the Java 17 {@code toList()} terminal operation.
     *
     * @return an immutable list containing the numbers 1 through 100
     */
    public static List<Integer> numbersOneToHundred() {
        return IntStream.rangeClosed(RANGE_START, RANGE_END)
                .boxed()
                .toList();
    }

    /**
     * Sample list of fruit names used for the alphabetical Stream examples.
     *
     * @return an immutable list of words
     */
    public static List<String> sampleWords() {
        return List.of(
                "Apple", "Banana", "Orange", "Kiwi", "Cherry",
                "Pear", "Grape", "Apricot", "Blueberry", "Mango"
        );
    }

    /**
     * Word list containing intentional duplicates, used to demonstrate
     * the {@code distinct()} Stream operation on alphabetical data.
     *
     * @return an immutable list of words with repeated entries
     */
    public static List<String> wordsWithDuplicates() {
        return List.of(
                "Apple", "Banana", "Apple", "Mango",
                "Banana", "Kiwi", "Mango", "Pear"
        );
    }
}

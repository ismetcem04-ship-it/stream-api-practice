package com.internship.streamapi;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/**
 * Demonstrates numerical Java Stream API operations on the list of
 * integers from 1 to 100 supplied by {@link SampleData}.
 * <p>
 * Every method focuses on exactly one Stream concept so that each
 * technique can be studied in isolation.
 */
public class NumberStreamExamples {

    private static final int DIVISOR_TWO = 2;
    private static final int DIVISOR_THREE = 3;
    private static final int DIVISOR_FOUR = 4;
    private static final int DIVISOR_FIVE = 5;
    private static final int GREATER_THAN_THRESHOLD = 50;
    private static final int ANY_MATCH_THRESHOLD = 90;
    private static final int FIRST_N = 10;

    private final List<Integer> numbers;

    public NumberStreamExamples(List<Integer> numbers) {
        this.numbers = numbers;
    }

    // ------------------------------------------------------------------
    // TASK 1
    // ------------------------------------------------------------------

    /**
     * Counts how many numbers are divisible by both 2 and 4, using
     * {@code stream()}, {@code filter()} and {@code count()}.
     *
     * @return the amount of numbers divisible by both 2 and 4
     */
    public long countDivisibleByBothTwoAndFour() {
        return numbers.stream()
                .filter(n -> n % DIVISOR_TWO == 0 && n % DIVISOR_FOUR == 0)
                .count();
    }

    // ------------------------------------------------------------------
    // TASK 2
    // ------------------------------------------------------------------

    /**
     * Counts the even numbers in the list using {@code filter()} and {@code count()}.
     *
     * @return the amount of even numbers
     */
    public long countEvenNumbers() {
        return numbers.stream()
                .filter(n -> n % DIVISOR_TWO == 0)
                .count();
    }

    /**
     * Sums all even numbers using {@code filter()}, {@code mapToInt()} and {@code sum()}.
     *
     * @return the sum of even numbers
     */
    public int sumEvenNumbers() {
        return numbers.stream()
                .filter(n -> n % DIVISOR_TWO == 0)
                .mapToInt(Integer::intValue)
                .sum();
    }

    /**
     * Counts the odd numbers in the list using {@code filter()} and {@code count()}.
     *
     * @return the amount of odd numbers
     */
    public long countOddNumbers() {
        return numbers.stream()
                .filter(n -> n % DIVISOR_TWO != 0)
                .count();
    }

    /**
     * Sums all odd numbers using {@code filter()}, {@code mapToInt()} and {@code sum()}.
     *
     * @return the sum of odd numbers
     */
    public int sumOddNumbers() {
        return numbers.stream()
                .filter(n -> n % DIVISOR_TWO != 0)
                .mapToInt(Integer::intValue)
                .sum();
    }

    // ------------------------------------------------------------------
    // TASK 3 - Additional numerical Stream examples
    // ------------------------------------------------------------------

    /**
     * Finds the maximum value using {@code mapToInt()} and {@code max()}.
     *
     * @return the largest number, wrapped in an Optional
     */
    public Optional<Integer> findMaximum() {
        return numbers.stream()
                .max(Comparator.naturalOrder());
    }

    /**
     * Finds the minimum value using {@code mapToInt()} and {@code min()}.
     *
     * @return the smallest number, wrapped in an Optional
     */
    public Optional<Integer> findMinimum() {
        return numbers.stream()
                .min(Comparator.naturalOrder());
    }

    /**
     * Calculates the average of all numbers using {@code mapToInt()} and {@code average()}.
     *
     * @return the average value, or 0.0 if the list is empty
     */
    public double calculateAverage() {
        return numbers.stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0.0);
    }

    /**
     * Filters numbers greater than 50 using {@code filter()}.
     *
     * @return numbers greater than 50
     */
    public List<Integer> numbersGreaterThanFifty() {
        return numbers.stream()
                .filter(n -> n > GREATER_THAN_THRESHOLD)
                .toList();
    }

    /**
     * Filters numbers divisible by 3 using {@code filter()}.
     *
     * @return numbers divisible by 3
     */
    public List<Integer> numbersDivisibleByThree() {
        return numbers.stream()
                .filter(n -> n % DIVISOR_THREE == 0)
                .toList();
    }

    /**
     * Filters numbers divisible by both 3 and 5 using {@code filter()}.
     *
     * @return numbers divisible by both 3 and 5
     */
    public List<Integer> numbersDivisibleByBothThreeAndFive() {
        return numbers.stream()
                .filter(n -> n % DIVISOR_THREE == 0 && n % DIVISOR_FIVE == 0)
                .toList();
    }

    /**
     * Squares every number using {@code map()}.
     *
     * @return the squares of all numbers
     */
    public List<Integer> squaresOfAllNumbers() {
        return numbers.stream()
                .map(n -> n * n)
                .toList();
    }

    /**
     * Demonstrates {@code distinct()} by extracting the distinct last digits
     * (0-9) of all numbers in the list.
     *
     * @return the distinct last digits found in the list, in ascending order
     */
    public List<Integer> distinctLastDigits() {
        return numbers.stream()
                .map(n -> n % 10)
                .distinct()
                .sorted()
                .toList();
    }

    /**
     * Sorts the numbers in ascending order using {@code sorted()}.
     *
     * @return the numbers sorted ascending
     */
    public List<Integer> sortAscending() {
        return numbers.stream()
                .sorted()
                .toList();
    }

    /**
     * Sorts the numbers in descending order using {@code sorted()} with a
     * reversed comparator.
     *
     * @return the numbers sorted descending
     */
    public List<Integer> sortDescending() {
        return numbers.stream()
                .sorted(Comparator.reverseOrder())
                .toList();
    }

    /**
     * Retrieves the first 10 numbers using {@code limit()}.
     *
     * @return the first 10 numbers
     */
    public List<Integer> firstTenNumbers() {
        return numbers.stream()
                .limit(FIRST_N)
                .toList();
    }

    /**
     * Skips the first 10 numbers using {@code skip()}.
     *
     * @return all numbers except the first 10
     */
    public List<Integer> skipFirstTenNumbers() {
        return numbers.stream()
                .skip(FIRST_N)
                .toList();
    }

    /**
     * Finds the first even number using {@code filter()} and {@code findFirst()}.
     *
     * @return the first even number, wrapped in an Optional
     */
    public Optional<Integer> findFirstEvenNumber() {
        return numbers.stream()
                .filter(n -> n % DIVISOR_TWO == 0)
                .findFirst();
    }

    /**
     * Checks whether any number is greater than 90 using {@code anyMatch()}.
     *
     * @return true if at least one number is greater than 90
     */
    public boolean isAnyNumberGreaterThanNinety() {
        return numbers.stream()
                .anyMatch(n -> n > ANY_MATCH_THRESHOLD);
    }

    /**
     * Checks whether all numbers are positive using {@code allMatch()}.
     *
     * @return true if every number is positive
     */
    public boolean areAllNumbersPositive() {
        return numbers.stream()
                .allMatch(n -> n > 0);
    }

    /**
     * Checks that no number is negative using {@code noneMatch()}.
     *
     * @return true if no number is negative
     */
    public boolean isNoNumberNegative() {
        return numbers.stream()
                .noneMatch(n -> n < 0);
    }

    /**
     * Sums all numbers using {@code reduce()} instead of a built-in
     * numeric collector, demonstrating manual accumulation.
     *
     * @return the total sum of all numbers in the list
     */
    public int sumAllNumbersUsingReduce() {
        return numbers.stream()
                .reduce(0, Integer::sum);
    }
}

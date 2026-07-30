package com.internship.streamapi;

import java.util.List;
import java.util.Map;

/**
 * Entry point of the Stream API internship assignment.
 * <p>
 * Runs every numerical and alphabetical Stream example and prints the
 * results to the console in a clearly organized, human-readable format.
 */
public class Main {

    private static final String SECTION_SEPARATOR = "=".repeat(60);
    private static final String ITEM_SEPARATOR = "-".repeat(60);

    public static void main(String[] args) {
        List<Integer> numbers = SampleData.numbersOneToHundred();
        NumberStreamExamples numberExamples = new NumberStreamExamples(numbers);

        List<String> words = SampleData.sampleWords();
        List<String> wordsWithDuplicates = SampleData.wordsWithDuplicates();
        WordStreamExamples wordExamples = new WordStreamExamples(words, wordsWithDuplicates);

        printHeader("JAVA STREAM API EXAMPLES");
        printTaskOne(numberExamples);
        printTaskTwo(numberExamples);
        printNumericalExamples(numberExamples);
        printAlphabeticalExamples(wordExamples);
        System.out.println(SECTION_SEPARATOR);
    }

    private static void printTaskOne(NumberStreamExamples examples) {
        System.out.println("Task 1");
        System.out.println("Numbers divisible by both 2 and 4");
        System.out.println("Result : " + examples.countDivisibleByBothTwoAndFour());
        System.out.println(ITEM_SEPARATOR);
    }

    private static void printTaskTwo(NumberStreamExamples examples) {
        System.out.println("Task 2");
        System.out.println("Even Numbers");
        System.out.println("Count : " + examples.countEvenNumbers());
        System.out.println("Sum   : " + examples.sumEvenNumbers());
        System.out.println();
        System.out.println("Odd Numbers");
        System.out.println("Count : " + examples.countOddNumbers());
        System.out.println("Sum   : " + examples.sumOddNumbers());
        System.out.println(ITEM_SEPARATOR);
    }

    private static void printNumericalExamples(NumberStreamExamples examples) {
        System.out.println("Task 3 - Additional Numerical Stream Examples");
        System.out.println();

        System.out.println("Maximum number             : " + examples.findMaximum().orElseThrow());
        System.out.println("Minimum number              : " + examples.findMinimum().orElseThrow());
        System.out.println("Average                     : " + examples.calculateAverage());
        System.out.println("Sum via reduce()            : " + examples.sumAllNumbersUsingReduce());
        System.out.println("Numbers > 50 (count)        : " + examples.numbersGreaterThanFifty().size());
        System.out.println("Divisible by 3 (count)      : " + examples.numbersDivisibleByThree().size());
        System.out.println("Divisible by 3 and 5 (count): " + examples.numbersDivisibleByBothThreeAndFive().size());
        System.out.println("Squares (first 5)           : " + examples.squaresOfAllNumbers().subList(0, 5));
        System.out.println("Distinct last digits        : " + examples.distinctLastDigits());
        System.out.println("Ascending sort (first 5)    : " + examples.sortAscending().subList(0, 5));
        System.out.println("Descending sort (first 5)   : " + examples.sortDescending().subList(0, 5));
        System.out.println("First 10 numbers            : " + examples.firstTenNumbers());
        System.out.println("Skip first 10 (first 5)     : " + examples.skipFirstTenNumbers().subList(0, 5));
        System.out.println("First even number           : " + examples.findFirstEvenNumber().orElseThrow());
        System.out.println("Any number > 90 ?            " + examples.isAnyNumberGreaterThanNinety());
        System.out.println("All numbers positive ?       " + examples.areAllNumbersPositive());
        System.out.println("No number negative ?         " + examples.isNoNumberNegative());
        System.out.println(ITEM_SEPARATOR);
    }

    private static void printAlphabeticalExamples(WordStreamExamples examples) {
        System.out.println("Task 3 - Additional Alphabetical Stream Examples");
        System.out.println();

        System.out.println("Alphabetical sort      : " + examples.sortAlphabetically());
        System.out.println("Reverse sort            : " + examples.sortReverseAlphabetically());
        System.out.println("Upper case              : " + examples.toUpperCaseWords());
        System.out.println("Lower case              : " + examples.toLowerCaseWords());
        System.out.println("Distinct (no duplicates): " + examples.removeDuplicates());
        System.out.println("Total word count        : " + examples.countTotalWords());
        System.out.println("Longest word            : " + examples.findLongestWord().orElseThrow());
        System.out.println("Shortest word           : " + examples.findShortestWord().orElseThrow());
        System.out.println("Words starting with 'A' : " + examples.wordsStartingWithA());
        System.out.println("Words ending with 'e'   : " + examples.wordsEndingWithE());
        System.out.println("Words containing 'a'    : " + examples.wordsContainingA());
        System.out.println("Words longer than 5     : " + examples.wordsLongerThanFive());
        System.out.println("Joined sentence         : " + examples.joinAllWords());
        System.out.println();
        System.out.println("Words grouped by first letter:");
        printGroupedWords(examples.groupWordsByFirstLetter());
        System.out.println(ITEM_SEPARATOR);
    }

    private static void printGroupedWords(Map<Character, List<String>> groupedWords) {
        groupedWords.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(entry -> System.out.println("  " + entry.getKey() + " -> " + entry.getValue()));
    }

    private static void printHeader(String title) {
        System.out.println(SECTION_SEPARATOR);
        System.out.println(title);
        System.out.println(SECTION_SEPARATOR);
    }
}

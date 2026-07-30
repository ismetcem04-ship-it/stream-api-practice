package com.internship.streamapi;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Demonstrates alphabetical Java Stream API operations on the word list
 * supplied by {@link SampleData}.
 * <p>
 * Every method focuses on exactly one Stream concept so that each
 * technique can be studied in isolation.
 */
public class WordStreamExamples {

    private static final int MIN_LONG_WORD_LENGTH = 5;
    private static final String PREFIX_A = "A";
    private static final String SUFFIX_E = "e";
    private static final String SUBSTRING_A = "a";
    private static final String WORD_SEPARATOR = " ";

    private final List<String> words;
    private final List<String> wordsWithDuplicates;

    public WordStreamExamples(List<String> words, List<String> wordsWithDuplicates) {
        this.words = words;
        this.wordsWithDuplicates = wordsWithDuplicates;
    }

    /**
     * Sorts the words alphabetically using {@code sorted()}.
     *
     * @return words sorted in ascending alphabetical order
     */
    public List<String> sortAlphabetically() {
        return words.stream()
                .sorted()
                .toList();
    }

    /**
     * Sorts the words in reverse alphabetical order using {@code sorted()}
     * with a reversed comparator.
     *
     * @return words sorted in descending alphabetical order
     */
    public List<String> sortReverseAlphabetically() {
        return words.stream()
                .sorted(Comparator.reverseOrder())
                .toList();
    }

    /**
     * Converts every word to upper case using {@code map()}.
     *
     * @return all words in upper case
     */
    public List<String> toUpperCaseWords() {
        return words.stream()
                .map(String::toUpperCase)
                .toList();
    }

    /**
     * Converts every word to lower case using {@code map()}.
     *
     * @return all words in lower case
     */
    public List<String> toLowerCaseWords() {
        return words.stream()
                .map(String::toLowerCase)
                .toList();
    }

    /**
     * Removes duplicate words using {@code distinct()}. Uses the
     * duplicate-containing sample list so the effect is visible.
     *
     * @return the distinct words, preserving encounter order
     */
    public List<String> removeDuplicates() {
        return wordsWithDuplicates.stream()
                .distinct()
                .toList();
    }

    /**
     * Counts the total number of words using {@code count()}.
     *
     * @return the amount of words in the list
     */
    public long countTotalWords() {
        return words.stream()
                .count();
    }

    /**
     * Finds the longest word using {@code max()} with a length comparator.
     *
     * @return the longest word, wrapped in an Optional
     */
    public Optional<String> findLongestWord() {
        return words.stream()
                .max(Comparator.comparingInt(String::length));
    }

    /**
     * Finds the shortest word using {@code min()} with a length comparator.
     *
     * @return the shortest word, wrapped in an Optional
     */
    public Optional<String> findShortestWord() {
        return words.stream()
                .min(Comparator.comparingInt(String::length));
    }

    /**
     * Filters words starting with "A" using {@code filter()}.
     *
     * @return words that start with "A"
     */
    public List<String> wordsStartingWithA() {
        return words.stream()
                .filter(word -> word.startsWith(PREFIX_A))
                .toList();
    }

    /**
     * Filters words ending with "e" using {@code filter()}.
     *
     * @return words that end with "e"
     */
    public List<String> wordsEndingWithE() {
        return words.stream()
                .filter(word -> word.toLowerCase().endsWith(SUFFIX_E))
                .toList();
    }

    /**
     * Filters words containing "a" using {@code filter()}.
     *
     * @return words that contain the letter "a"
     */
    public List<String> wordsContainingA() {
        return words.stream()
                .filter(word -> word.toLowerCase().contains(SUBSTRING_A))
                .toList();
    }

    /**
     * Filters words longer than five characters using {@code filter()}.
     *
     * @return words with more than five characters
     */
    public List<String> wordsLongerThanFive() {
        return words.stream()
                .filter(word -> word.length() > MIN_LONG_WORD_LENGTH)
                .toList();
    }

    /**
     * Groups words by their first letter using {@code collect()} and
     * {@code groupingBy()}.
     *
     * @return a map of first letter to the words starting with that letter
     */
    public Map<Character, List<String>> groupWordsByFirstLetter() {
        return words.stream()
                .collect(Collectors.groupingBy(word -> word.charAt(0)));
    }

    /**
     * Joins all words into a single sentence using {@code collect()} and
     * {@code joining()}.
     *
     * @return all words joined by a single space
     */
    public String joinAllWords() {
        return words.stream()
                .collect(Collectors.joining(WORD_SEPARATOR));
    }
}

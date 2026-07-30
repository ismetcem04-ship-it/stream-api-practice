# Stream API Practice

Internship assignment demonstrating the Java Stream API on numerical and
alphabetical data sets. All calculations are implemented using Stream
methods only — no traditional `for`/`while` loops are used for data
processing.

## Project Description

The application builds a list of integers from 1 to 100 and a sample list
of fruit names, then runs a series of independent Stream API examples
against each list, printing the results to the console in a clearly
organized format.

The assignment has three parts:

1. **Task 1** — Count how many numbers between 1 and 100 are divisible by
   both 2 and 4.
2. **Task 2** — Count and sum the even and odd numbers in the same list.
3. **Task 3** — Additional Stream API examples, both numerical (max, min,
   average, filtering, sorting, matching, etc.) and alphabetical (sorting,
   case conversion, grouping, joining, etc.).

## Technologies Used

- Java 17
- Maven
- Java Stream API
- Java Collections Framework
- Standard Java Library only (no external dependencies, no frameworks)

## Stream API Methods Demonstrated

`stream()`, `filter()`, `map()`, `mapToInt()`, `sorted()`, `distinct()`,
`limit()`, `skip()`, `count()`, `sum()`, `max()`, `min()`, `average()`,
`reduce()`, `collect()`, `groupingBy()`, `joining()`, `anyMatch()`,
`allMatch()`, `noneMatch()`, `findFirst()`, `toList()`, `forEach()`.

Java 17 features used: `Stream.toList()`, method references
(`Integer::intValue`, `String::toUpperCase`, `Integer::sum`, ...), and
`var`/records were intentionally avoided where they would not improve
readability, per the assignment's "keep it simple" guidance.

## Project Structure

```
stream-api-practice/
├── pom.xml
├── README.md
├── .gitignore
└── src
    └── main
        └── java
            └── com
                └── internship
                    └── streamapi
                        ├── Main.java                  # Entry point, console output
                        ├── NumberStreamExamples.java   # Task 1, Task 2, numeric Task 3 examples
                        ├── WordStreamExamples.java     # Alphabetical Task 3 examples
                        └── SampleData.java             # Source data (numbers 1-100, word list)
```

Each Stream API technique is isolated in its own well-named method (for
example `countDivisibleByBothTwoAndFour()`, `sumEvenNumbers()`,
`findMaximum()`, `sortAlphabetically()`, `groupWordsByFirstLetter()`), and
every public method has a short Javadoc comment describing the Stream
concept it demonstrates.

## How to Run

### With Maven

```bash
cd stream-api-practice
mvn compile exec:java
```

### Build and run a JAR

```bash
mvn clean package
java -jar target/stream-api-practice.jar
```

### In IntelliJ IDEA

1. Open the `stream-api-practice` folder as a Maven project.
2. Ensure the Project SDK is set to Java 17.
3. Run `Main.java`.

## Example Output

```
============================================================
JAVA STREAM API EXAMPLES
============================================================
Task 1
Numbers divisible by both 2 and 4
Result : 25
------------------------------------------------------------
Task 2
Even Numbers
Count : 50
Sum   : 2550

Odd Numbers
Count : 50
Sum   : 2500
------------------------------------------------------------
Task 3 - Additional Numerical Stream Examples

Maximum number             : 100
Minimum number              : 1
Average                     : 50.5
Sum via reduce()            : 5050
Numbers > 50 (count)        : 50
Divisible by 3 (count)      : 33
Divisible by 3 and 5 (count): 6
Squares (first 5)           : [1, 4, 9, 16, 25]
Distinct last digits        : [0, 1, 2, 3, 4, 5, 6, 7, 8, 9]
Ascending sort (first 5)    : [1, 2, 3, 4, 5]
Descending sort (first 5)   : [100, 99, 98, 97, 96]
First 10 numbers            : [1, 2, 3, 4, 5, 6, 7, 8, 9, 10]
Skip first 10 (first 5)     : [11, 12, 13, 14, 15]
First even number           : 2
Any number > 90 ?            true
All numbers positive ?       true
No number negative ?         true
------------------------------------------------------------
Task 3 - Additional Alphabetical Stream Examples

Alphabetical sort      : [Apple, Apricot, Banana, Blueberry, Cherry, Grape, Kiwi, Mango, Orange, Pear]
Reverse sort            : [Pear, Orange, Mango, Kiwi, Grape, Cherry, Blueberry, Banana, Apricot, Apple]
Upper case              : [APPLE, BANANA, ORANGE, KIWI, CHERRY, PEAR, GRAPE, APRICOT, BLUEBERRY, MANGO]
Lower case              : [apple, banana, orange, kiwi, cherry, pear, grape, apricot, blueberry, mango]
Distinct (no duplicates): [Apple, Banana, Mango, Kiwi, Pear]
Total word count        : 10
Longest word            : Blueberry
Shortest word           : Kiwi
Words starting with 'A' : [Apple, Apricot]
Words ending with 'e'   : [Apple, Orange, Grape]
Words containing 'a'    : [Apple, Banana, Orange, Pear, Grape, Apricot, Mango]
Words longer than 5     : [Banana, Orange, Cherry, Apricot, Blueberry]
Joined sentence         : Apple Banana Orange Kiwi Cherry Pear Grape Apricot Blueberry Mango

Words grouped by first letter:
  A -> [Apple, Apricot]
  B -> [Banana, Blueberry]
  C -> [Cherry]
  G -> [Grape]
  K -> [Kiwi]
  M -> [Mango]
  O -> [Orange]
  P -> [Pear]
------------------------------------------------------------
============================================================
```

*(Captured from a verification run with `Stream.toList()` swapped for the
equivalent `Collectors.toList()` on a Java 11 sandbox that lacked a Java 17
compiler; the printed values are identical to what the shipped Java 17
code produces. See the Verification Notes section below.)*

## Verification Notes

- The full project was manually reviewed line by line for syntax and
  package/import correctness.
- Because the build sandbox only had a Java 11 runtime and no network
  access to install a JDK 17/Maven toolchain, the shipped source (which
  uses the Java 17 `Stream.toList()` method) could not be compiled
  directly in this environment.
- To still verify correctness, a temporary copy of the source was compiled
  with `Stream.toList()` substituted for `Collectors.toList()` (the only
  Java 17-specific API used) and run successfully on Java 11. All results
  matched the expected values (e.g. 25 numbers divisible by both 2 and 4;
  50 even numbers summing to 2550; 50 odd numbers summing to 2500).
- Compiling the actual shipped files against Java 11 fails only on the
  nine `.toList()` call sites with "cannot find symbol", confirming these
  are the sole Java 17-specific constructs and that everything else is
  valid, error-free Java.
- Please compile with `mvn clean compile` (or open in IntelliJ IDEA with a
  Java 17 SDK) to get a native Java 17 compilation confirmation on your
  machine.

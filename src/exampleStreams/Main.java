package exampleStreams;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {

    record Employee(int id, String name, String dept, String city, double salary, List<String> skills) {}

    public static void main(String[] args) {
        // --- SHARED TEST DATA ---
        List<Employee> employees = List.of(
                new Employee(1, "Alice", "IT", "Hyderabad", 95000, List.of("Java", "Spring", "Kafka")),
                new Employee(2, "Bob", "HR", "Pune", 60000, List.of("Recruiting", "Excel")),
                new Employee(3, "Charlie", "IT", "Hyderabad", 120000, List.of("Java", "AWS", "Docker")),
                new Employee(4, "Diana", "Finance", "Bengaluru", 85000, List.of("Excel", "SQL")),
                new Employee(5, "Evan", "IT", "Pune", 65000, List.of("React", "JavaScript")),
                new Employee(6, "Frank", "Finance", "Hyderabad", 110000, List.of("SQL", "Python")),
                new Employee(7, "Grace", "HR", "Hyderabad", 55000, List.of("Onboarding", "Excel")),
                new Employee(8, "Heidi", "IT", "Bengaluru", 120000, List.of("Java", "Microservices"))
        );

        List<Employee> employeesWithNullSkills = List.of(
                new Employee(1, "Alice", "IT", "Hyderabad", 95000, List.of("Java", "Spring")),
                new Employee(2, "Bob", "HR", "Pune", 60000, null),
                new Employee(3, "Charlie", "IT", "Hyderabad", 120000, List.of("Java", "AWS"))
        );

        List<Integer> numbers = List.of(1, 2, 3, 2, 4, 5, 3, 6, 5, 8, 3, 4, 6);
        List<Integer> sortedNums = List.of(2, 4, 6, 7, 8, 10);
        List<Integer> signedNums = List.of(-5, 0, 3, -1, 8, 0, -2);
        List<Integer> listA = List.of(1, 2, 3, 4);
        List<Integer> listB = List.of(3, 4, 5, 6);
        int[] primitiveArr = {5, 2, 9, 1, 7, 9};
        int[] rangeArr = {1, 2, 4, 6, 7, 10};
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};

        String word = "swiss";
        String sentence = "Java streams make Java code clean and streams are powerful";
        List<String> anagramWords = List.of("eat", "tea", "tan", "ate", "nat", "bat");
        List<String> nullableWords = Arrays.asList("Java", null, "Spring", "Java", null, "Kafka");
        List<String> mixedWords = List.of("madam", "java", "racecar", "stream", "level");
        Map<String, Integer> scores = Map.of("Alice", 85, "Bob", 95, "Charlie", 78);
        List<Optional<String>> optList = List.of(
                Optional.of("Java"), Optional.empty(), Optional.of("Spring"), Optional.of("Kafka")
        );

        // =========================================================================
        // LEVEL 1: EASY (Q1 - Q4)
        // =========================================================================
        // Q1: Names of IT employees earning > 70,000 sorted by salary desc
        // Expected: [Charlie, Heidi, Alice]
        // TODO: System.out.println("Q1: " + ...);

        // Q2: Partition numbers into even (true) and odd (false)
        // Expected: {false=[1, 3, 5, 3, 5, 3], true=[2, 2, 4, 6, 8, 4, 6]}
        // TODO: System.out.println("Q2: " + ...);

        // Q3: First non-repeating character in "swiss"
        // Expected: w
        // TODO: System.out.println("Q3: " + ...);

        // Q4: Duplicate numbers and their counts preserving encounter order
        // Expected: {2=2, 3=3, 4=2, 5=2, 6=2}
        // TODO: System.out.println("Q4: " + ...);

        // =========================================================================
        // LEVEL 2: INTERMEDIATE (Q5 - Q10)
        // =========================================================================
        // Q5: Highest-paid employee in each department
        // Expected: Finance=Frank (110k), HR=Bob (60k), IT=Charlie (120k)
        // TODO: System.out.println("Q5: " + ...);

        // Q6: Average salary per department
        // Expected: {Finance=97500.0, HR=57500.0, IT=100000.0}
        // TODO: System.out.println("Q6: " + ...);

        // Q7: Second highest distinct salary across all employees
        // Expected: 110000.0
        // TODO: System.out.println("Q7: " + ...);

        // Q8: Sorted list of all unique employee skills
        // Expected: [AWS, Docker, Excel, Java, JavaScript, Kafka, Microservices, Onboarding, Python, React, Recruiting, SQL, Spring]
        // TODO: System.out.println("Q8: " + ...);

        // Q9: Map<String, List<String>> of dept -> employee names
        // Expected: {Finance=[Diana, Frank], HR=[Bob, Grace], IT=[Alice, Charlie, Evan, Heidi]}
        // TODO: System.out.println("Q9: " + ...);

        // Q10: Most frequent word in sentence (case-insensitive)
        // Expected: java (or streams)
        // TODO: System.out.println("Q10: " + ...);

        // =========================================================================
        // LEVEL 3: ADVANCED (Q11 - Q15)
        // =========================================================================
        // Q11: Top 2 highest-paid employee names per department
        // Expected: {Finance=[Frank, Diana], HR=[Bob, Grace], IT=[Charlie, Heidi]}
        // TODO: System.out.println("Q11: " + ...);

        // Q12: Department with highest total salary payout
        // Expected: IT
        // TODO: System.out.println("Q12: " + ...);

        // Q13: Single-pass min & max salary using Collectors.teeing
        // Expected: Min: 55000.0, Max: 120000.0
        // TODO: System.out.println("Q13: " + ...);

        // Q14: Group anagrams together
        // Expected: [[eat, tea, ate], [tan, nat], [bat]]
        // TODO: System.out.println("Q14: " + ...);

        // Q15: Multi-level grouping: dept -> city -> employee count
        // Expected: {Finance={Bengaluru=1, Hyderabad=1}, HR={Hyderabad=1, Pune=1}, IT={Bengaluru=1, Hyderabad=2, Pune=1}}
        // TODO: System.out.println("Q15: " + ...);

        // =========================================================================
        // LEVEL 4: TRICKY INTERVIEW TRAPS & COLLECTORS (Q16 - Q35)
        // =========================================================================
        // Q16: Duplicate counts as List<int[]> preserving encounter order, printed cleanly
        // Expected: [[2, 2], [3, 3], [4, 2], [5, 2], [6, 2]]
        // TODO: List<int[]> q16 = ...
        // System.out.println("Q16: " + q16.stream().map(Arrays::toString).toList());

        // Q17: Map<String, Double> of dept -> highest salary using Collectors.toMap
        // Expected: {Finance=110000.0, HR=60000.0, IT=120000.0}
        // TODO: System.out.println("Q17: " + ...);

        // Q18: Count frequencies in nullableWords without NPE (map null -> "UNKNOWN")
        // Expected: {Java=2, UNKNOWN=2, Spring=1, Kafka=1}
        // TODO: System.out.println("Q18: " + ...);

        // Q19: 2nd largest distinct int from primitiveArr
        // Expected: 7
        // TODO: System.out.println("Q19: " + ...);

        // Q20: Map<String, Integer> count of employees per department (Integer, not Long)
        // Expected: {Finance=2, HR=2, IT=4}
        // TODO: System.out.println("Q20: " + ...);

        // Q21: All words tied for maximum frequency in sentence (case-insensitive)
        // Expected: [java, streams]
        // TODO: System.out.println("Q21: " + ...);

        // Q22: Sum of all even numbers in 2D int[][] matrix
        // Expected: 20
        // TODO: System.out.println("Q22: " + ...);

        // Q23: Sorted unique skills from employeesWithNullSkills without NPE
        // Expected: [AWS, Java, Spring]
        // TODO: System.out.println("Q23: " + ...);

        // Q24: LinkedHashMap<Integer, String> of id -> name preserving insertion order
        // Expected: {1=Alice, 2=Bob, 3=Charlie, 4=Diana, 5=Evan, 6=Frank, 7=Grace, 8=Heidi}
        // TODO: System.out.println("Q24: " + ...);

        // Q25: Unique sorted department names joined as "[Finance | HR | IT]"
        // Expected: [Finance | HR | IT]
        // TODO: System.out.println("Q25: " + ...);

        // Q26: DoubleSummaryStatistics for IT department salaries
        // Expected: count=4, sum=400000.0, min=65000.0, average=100000.0, max=120000.0
        // TODO: System.out.println("Q26: " + ...);

        // Q27: Check if ALL IT employees earn > 60,000
        // Expected: true
        // TODO: System.out.println("Q27: " + ...);

        // Q28: Take elements from sortedNums WHILE they are even (takeWhile)
        // Expected: [2, 4, 6]
        // TODO: System.out.println("Q28: " + ...);

        // Q29: Group by dept for salary > 100,000, keeping empty lists for depts with 0 matches
        // Expected: {Finance=[Frank], HR=[], IT=[Charlie, Heidi]}
        // TODO: System.out.println("Q29: " + ...);

        // Q30: Map<String, Set<String>> of dept -> unique skills using Collectors.flatMapping
        // Expected: {Finance=[Excel, SQL, Python], HR=[Recruiting, Excel, Onboarding], IT=[Java, Spring, Kafka, AWS, Docker, React, JavaScript, Microservices]}
        // TODO: System.out.println("Q30: " + ...);

        // Q31: Sort nullableWords alphabetically with nulls placed last
        // Expected: [Java, Java, Kafka, Spring, null, null]
        // TODO: System.out.println("Q31: " + ...);

        // Q32: First 8 Fibonacci numbers using Stream.iterate
        // Expected: [0, 1, 1, 2, 3, 5, 8, 13]
        // TODO: System.out.println("Q32: " + ...);

        // Q33: Merge listA and listB removing duplicates while preserving order
        // Expected: [1, 2, 3, 4, 5, 6]
        // TODO: System.out.println("Q33: " + ...);

        // Q34: Find common elements (intersection) between listA and listB
        // Expected: [3, 4]
        // TODO: System.out.println("Q34: " + ...);

        // Q35: Find missing integers in range 1..10 from rangeArr
        // Expected: [3, 5, 8, 9]
        // TODO: System.out.println("Q35: " + ...);

        // =========================================================================
        // LEVEL 5: STRINGS, NUMBERS & SENIOR ARCHITECT SCENARIOS (Q36 - Q50)
        // =========================================================================
        // Q36: Filter palindromes from mixedWords
        // Expected: [madam, racecar, level]
        // TODO: System.out.println("Q36: " + ...);

        // Q37: Longest word in sentence
        // Expected: powerful
        // TODO: System.out.println("Q37: " + ...);

        // Q38: First repeating character in "swiss"
        // Expected: s
        // TODO: System.out.println("Q38: " + ...);

        // Q39: Frequency of non-space chars in "Java Streams" (lowercase, sorted by char)
        // Expected: {a=3, e=1, j=1, m=1, r=1, s=2, t=1, v=1}
        // TODO: System.out.println("Q39: " + ...);

        // Q40: Reverse each word in "Java Streams API" preserving word order
        // Expected: avaJ smaertS IPA
        // TODO: System.out.println("Q40: " + ...);

        // Q41: Sum of digits of 9875
        // Expected: 29
        // TODO: System.out.println("Q41: " + ...);

        // Q42: Group signedNums into "NEGATIVE", "ZERO", and "POSITIVE"
        // Expected: {NEGATIVE=[-5, -1, -2], ZERO=[0, 0], POSITIVE=[3, 8]}
        // TODO: System.out.println("Q42: " + ...);

        // Q43: Sort scores map by value descending into a LinkedHashMap
        // Expected: {Bob=95, Alice=85, Charlie=78}
        // TODO: System.out.println("Q43: " + ...);

        // Q44: 3rd smallest distinct integer in primitiveArr
        // Expected: 5
        // TODO: System.out.println("Q44: " + ...);

        // Q45: Check if "listen" and "silent" are anagrams
        // Expected: true
        // TODO: System.out.println("Q45: " + ...);

        // Q46: Partition mixedWords by length > 5
        // Expected: {false=[madam, java, level], true=[racecar, stream]}
        // TODO: System.out.println("Q46: " + ...);

        // Q47: Map<String, Double> of dept -> total salary expenditure
        // Expected: {Finance=195000.0, HR=115000.0, IT=400000.0}
        // TODO: System.out.println("Q47: " + ...);

        // Q48: Name of the lowest-paid employee
        // Expected: Grace
        // TODO: System.out.println("Q48: " + ...);

        // Q49: Extract all present strings from optList using Optional::stream
        // Expected: [Java, Spring, Kafka]
        // TODO: System.out.println("Q49: " + ...);

        // Q50: Custom Collector.of() joining uppercase employee names with " | "
        // Expected: ALICE | BOB | CHARLIE | DIANA | EVAN | FRANK | GRACE | HEIDI
        // TODO: System.out.println("Q50: " + ...);
    }
}

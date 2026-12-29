package exampleStreams;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StreamsPractice {

    public static void main(String[] args) {
        // --- SHARED TEST DATA ---
        List<Employee> employees = List.of(
                new Employee(1, "Alice", "IT", "Hyderabad", 95000,
                        List.of("Java", "Spring", "Kafka")),
                new Employee(2, "Bob", "HR", "Pune", 60000,
                        List.of("Recruiting", "Excel")),
                new Employee(3, "Charlie", "IT", "Hyderabad", 120000,
                        List.of("Java", "AWS", "Docker")),
                new Employee(4, "Diana", "Finance", "Bengaluru", 85000,
                        List.of("Excel", "SQL")),
                new Employee(5, "Evan", "IT", "Pune", 65000,
                        List.of("React", "JavaScript")),
                new Employee(6, "Frank", "Finance", "Hyderabad", 110000,
                        List.of("SQL", "Python")),
                new Employee(7, "Grace", "HR", "Hyderabad", 55000,
                        List.of("Onboarding", "Excel")),
                new Employee(8, "Heidi", "IT", "Bengaluru", 120000,
                        List.of("Java", "Microservices")));

        List<Employee> employeesWithNullSkills = List.of(
                new Employee(1, "Alice", "IT", "Hyderabad", 95000,
                        List.of("Java", "Spring")),
                new Employee(2, "Bob", "HR", "Pune", 60000, null),
                new Employee(3, "Charlie", "IT", "Hyderabad", 120000,
                        List.of("Java", "AWS")));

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
        List<String> anagramWords = List.of("eat", "tea", "tan", "ate", "nat",
                "bat");
        List<String> nullableWords = Arrays.asList("Java", null, "Spring",
                "Java", null, "Kafka");
        List<String> mixedWords = List.of("madam", "java", "racecar", "stream",
                "level");
        Map<String, Integer> scores = Map.of("Alice", 85, "Bob", 95, "Charlie",
                78);
        List<Optional<String>> optList = List.of(Optional.of("Java"),
                Optional.empty(), Optional.of("Spring"), Optional.of("Kafka"));

        // =========================================================================
        // LEVEL 1: EASY (Q1 - Q4)
        // =========================================================================
        // Q1: Names of IT employees earning > 70,000 sorted by salary desc
        // Expected: [Charlie, Heidi, Alice]
        // TODO: System.out.println("Q1: " + ...);
        /*System.out.println(employees.stream()
                .filter(e -> e.salary > 70000 && e.dept.equalsIgnoreCase("IT"))
                .sorted(Comparator.comparing(Employee::salary)
                        .reversed())
                .map(Employee::name)
                .toList());*/

        // Q2: Partition numbers into even (true) and odd (false)
        // Expected: {false=[1, 3, 5, 3, 5, 3], true=[2, 2, 4, 6, 8, 4, 6]}
        // TODO: System.out.println("Q2: " + ...);
        /**
         * System.out.println(numbers.stream().collect(Collectors
         .partitioningBy(e -> e % 2 == 0)));
         */
        // Q3: First non-repeating character in "swiss"
        // Expected: w
        // TODO: System.out.println("Q3: " + ...);
        /*System.out.println("swiss".chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(
                Function.identity(),LinkedHashMap::new,Collectors.counting()))
                .entrySet().stream().filter(e->e.getValue()==1).map(
                Map.Entry::getKey).findFirst().orElse(null));*/

        // Q4: Duplicate numbers and their counts preserving encounter order
        // Expected: {2=2, 3=3, 4=2, 5=2, 6=2}
        // TODO: System.out.println("Q4: " + ...);
        /*System.out.println(numbers.stream()
                .collect(Collectors.groupingBy(Function.identity(),
                        LinkedHashMap::new, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(e -> e.getValue() > 1)
                .collect(Collectors.toMap(Map.Entry::getKey,
                        Map.Entry::getValue, (oldVal, newVal) -> oldVal,
                        LinkedHashMap<Integer, Long>::new))
                .toString());*/
        // =========================================================================
        // LEVEL 2: INTERMEDIATE (Q5 - Q10)
        // =========================================================================
        // Q5: Highest-paid employee in each department
        // Expected: Finance=Frank (110k), HR=Bob (60k), IT=Charlie (120k)
        // TODO: System.out.println("Q5: " + ...);
       /* System.out.println(employees.stream()
                .collect(Collectors.groupingBy(Employee::dept, HashMap::new,
                        Collectors.maxBy(
                                Comparator.comparing(Employee::salary))))
                .entrySet()
                .stream()
                .filter(e -> e.getValue() != null)
                .map(e -> e.getKey() + "=" + e.getValue()
                        .get().name)
                .collect(Collectors.joining(",")));*/
        // Q6: Average salary per department
        // Expected: {Finance=97500.0, HR=57500.0, IT=100000.0}
        // TODO: System.out.println("Q6: " + ...);
        /*System.out.println(employees.stream()
                .collect(Collectors.groupingBy(Employee::dept, HashMap::new,
                        Collectors.averagingDouble(Employee::salary)))
                .toString());*/

        // Q7: Second highest distinct salary across all employees
        // Expected: 110000.0
        // TODO: System.out.println("Q7: " + ...);
        /*System.out.println(employees.stream()
                .sorted(Comparator.comparing(Employee::salary).reversed())
                .map(e -> e.salary)
                .distinct()
                .skip(1)
                .findFirst()
                .orElse(0.00));*/
        // Q8: Sorted list of all unique employee skills
        // Expected: [AWS, Docker, Excel, Java, JavaScript, Kafka, Microservices, Onboarding, Python, React, Recruiting, SQL, Spring]
        // TODO: System.out.println("Q8: " + ...);
        //System.out.println(employees.stream().flatMap(e->e.skills.stream())
        // .distinct().toList());
        // Q9: Map<String, List<String>> of dept -> employee names
        // Expected: {Finance=[Diana, Frank], HR=[Bob, Grace], IT=[Alice, Charlie, Evan, Heidi]}
        // TODO: System.out.println("Q9: " + ...);
        /*System.out.println(employees.stream()
                .collect(Collectors.groupingBy(Employee::dept, TreeMap::new,
                        Collectors.mapping(Employee::name,
                                Collectors.toList())))
                .toString());*/
        // Q10: Most frequent word in sentence (case-insensitive)
        // Expected: java (or streams)
        // TODO: System.out.println("Q10: " + ...);
       /* System.out.println(Arrays.stream(sentence.split("\\s+"))
                .toList()
                .stream()
                .collect(
                        Collectors.groupingBy(Function.identity(), HashMap::new,
                                Collectors.counting()))
                .entrySet()
                .stream()
                .max(Comparator.comparing(e -> e.getValue()
                        .intValue()))
                .map(Map.Entry::getKey)
                .get());*/

        // =========================================================================
        // LEVEL 3: ADVANCED (Q11 - Q15)
        // =========================================================================
        // Q11: Top 2 highest-paid employee names per department
        // Expected: {Finance=[Frank, Diana], HR=[Bob, Grace], IT=[Charlie, Heidi]}
        // TODO: System.out.println("Q11: " + ...);
        /*System.out.println(employees.stream()
                .collect(Collectors.groupingBy(Employee::dept,
                        HashMap::new,
                        Collectors.collectingAndThen(Collectors.toList(),
                                list -> list.stream()
                                        .sorted(Comparator.comparing(
                                                        Employee::salary)
                                                .reversed())
                                        .limit(2)
                                        .map(Employee::name)
                                        .toList())))
                .toString());*/

        // Q12: Department with highest total salary payout
        // Expected: IT
        // TODO: System.out.println("Q12: " + ...);
       /* System.out.println(employees.stream()
                .max(Comparator.comparing(Employee::salary))
                .map(Employee::dept)
                .get());*/

        // Q13: Single-pass min & max salary using Collectors.teeing
        // Expected: Min: 55000.0, Max: 120000.0
        // TODO: System.out.println("Q13: " + ...);
        /*String output =employees.stream()
                .collect(Collectors.teeing(Collectors.maxBy(
                                Comparator.comparing(Employee::salary)),
                        Collectors.minBy(
                                Comparator.comparing(Employee::salary)), (
                                maxOut,
                                minOut
                        ) -> Map.of("min", minOut.orElseThrow(), "max",
                                maxOut.orElseThrow())))
                .entrySet()
                .stream()
                .map(e->String.valueOf(e.getKey() + ":" + e.getValue()
                        .salary()))
                .collect(Collectors.joining(", "));
        System.out.println(output);*/
        // Q14: Group anagrams together
        // Expected: [[eat, tea, ate], [tan, nat], [bat]]
        // TODO: System.out.println("Q14: " + ...);
        /*System.out.println(new ArrayList<>(anagramWords.stream().collect(Collectors.groupingBy(e->{
                    char[] chars= e.toCharArray();
                    Arrays.sort(chars);
                    return new String(chars);
                },LinkedHashMap::new,Collectors.toList()
        )).values()));*/
        // Q15: Multi-level grouping: dept -> city -> employee count
        // Expected: {Finance={Bengaluru=1, Hyderabad=1}, HR={Hyderabad=1, Pune=1}, IT={Bengaluru=1, Hyderabad=2, Pune=1}}
        // TODO: System.out.println("Q15: " + ...);
       /* System.out.println(employees.stream()
                .collect(Collectors.groupingBy(Employee::dept,
                        TreeMap::new,
                        Collectors.groupingBy(Employee::city, TreeMap::new,
                                Collectors.counting())
                )).toString());*/

        // =========================================================================
        // LEVEL 4: TRICKY INTERVIEW TRAPS & COLLECTORS (Q16 - Q35)
        // =========================================================================
        // Q16: Duplicate counts as List<int[]> preserving encounter order, printed cleanly
        // Expected: [[2, 2], [3, 3], [4, 2], [5, 2], [6, 2]]
        // TODO: List<int[]> q16 = ...
        List<int[]> q16=
                numbers.stream()
                        .collect(Collectors.groupingBy(Function.identity(),
                                LinkedHashMap::new, Collectors.counting()))
                        .entrySet()
                        .stream()
                        .filter(e->e.getValue()>1)
                        .map(e -> new int[]{e.getKey(), e.getValue().intValue()})
                        .toList();
//         System.out.println("Q16: " + q16.stream().map(Arrays::toString).toList());

        // Q17: Map<String, Double> of dept -> highest salary using Collectors.toMap
        // Expected: {Finance=110000.0, HR=60000.0, IT=120000.0}
        // TODO: System.out.println("Q17: " + ...);
        /*System.out.println("Q17: " + employees.stream().collect(Collectors.toMap(Employee::dept,
                Employee::salary,Math::max,TreeMap::new)).toString());*/
        // Q18: Count frequencies in nullableWords without NPE (map null -> "UNKNOWN")
        // Expected: {Java=2, UNKNOWN=2, Spring=1, Kafka=1}
        // TODO: System.out.println("Q18: " + ...);
        /*System.out.println("Q18: " + nullableWords.stream()
                .collect(Collectors.groupingBy(e -> {
                    return e != null ? e : "UNKNOWN";
                }, TreeMap::new, Collectors.counting()))
                .toString());*/
        // Q19: 2nd largest distinct int from primitiveArr
        // Expected: 7
        // TODO: System.out.println("Q19: " + ...);
       /* System.out.println("Q19: "+ Arrays.stream(primitiveArr)
                .mapToObj(e -> Integer.valueOf(e))
                .sorted(Comparator.reverseOrder())
                .distinct()
                .skip(1)
                .findFirst()
                .orElse(0));*/
        // Q20: Map<String, Integer> count of employees per department (Integer, not Long)
        // Expected: {Finance=2, HR=2, IT=4}
        // TODO: System.out.println("Q20: " + ...);
        /*System.out.println("Q20: " + employees.stream()
                .collect(Collectors.groupingBy(Employee::dept,
                        TreeMap::new,
                        Collectors.collectingAndThen(Collectors.counting(),
                                Long::intValue))));*/
        // Q21: All words tied for maximum frequency in sentence (case-insensitive)
        // Expected: [java, streams]
        // TODO: System.out.println("Q21: " + ...);
//        System.out.println("Q21: " + ...);
        /*List<String> topWords = Arrays.stream(sentence.toLowerCase().split("\\W+"))
                .filter(w -> !w.isBlank())
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream()
                .collect(Collectors.groupingBy(
                        Map.Entry::getValue,
                        TreeMap::new,
                        Collectors.mapping(Map.Entry::getKey, Collectors.toList())
                ))
                .lastEntry()
                .getValue();

        System.out.println("Q21: " + topWords);*/
        // Q22: Sum of all even numbers in 2D int[][] matrix
        // Expected: 20
        // TODO: System.out.println("Q22: " + ...);

       /* System.out.println("Q22: " + Arrays.stream(matrix)
                .flatMapToInt(Arrays::stream)
                .filter(n -> n % 2 == 0)
                .sum());*/
        // Q23: Sorted unique skills from employeesWithNullSkills without NPE
        // Expected: [AWS, Java, Spring]
        // TODO: System.out.println("Q23: " + ...);
       /* System.out.println("Q23: " + employeesWithNullSkills.stream()
                .filter(e -> e.skills != null && !e.skills.isEmpty())
                .flatMap(e -> e.skills.stream())
                .distinct()
                .toList());*/
       /* System.out.println(employeesWithNullSkills.stream()
                .map(Employee::skills)
                .filter(Objects::nonNull)
                .flatMap(Collection::stream)
                .distinct()
                .toList());*/
        // Q24: LinkedHashMap<Integer, String> of id -> name preserving insertion order
        // Expected: {1=Alice, 2=Bob, 3=Charlie, 4=Diana, 5=Evan, 6=Frank, 7=Grace, 8=Heidi}
        // TODO: System.out.println("Q24: " + ...);
        /*System.out.println("Q24: " + employees.stream()
                .collect(Collectors.toMap(Employee::id, Employee::name,
                        (o, n) -> o, LinkedHashMap::new))
                .toString());*/
        // Q25: Unique sorted department names joined as "[Finance | HR | IT]"
        // Expected: [Finance | HR | IT]
        // TODO: System.out.println("Q25: " + ...);
        /*System.out.println("Q25: " + employees.stream()
                .map(Employee::dept)
                        .distinct()
                .sorted()
                .collect(Collectors.joining(" | ","[","]")));*/
        // Q26: DoubleSummaryStatistics for IT department salaries
        // Expected: count=4, sum=400000.0, min=65000.0, average=100000.0, max=120000.0
        // TODO: System.out.println("Q26: " + ...);
       /* System.out.println("Q26: " + employees.stream()
                .filter(e -> e.dept.equalsIgnoreCase("IT"))
                .mapToDouble(Employee::salary)
                .summaryStatistics());*/
        // Q27: Check if ALL IT employees earn > 60,000
        // Expected: true
        // TODO: System.out.println("Q27: " + ...);
/*
        System.out.println("Q27: " + employees.stream()
                .filter(e -> e.dept.equalsIgnoreCase("IT"))
                .allMatch(e -> e.salary > 60000));
*/
        // Q28: Take elements from sortedNums WHILE they are even (takeWhile)
        // Expected: [2, 4, 6]
        // TODO: System.out.println("Q28: " + ...);
       /* System.out.println("Q28: " + sortedNums.stream()
                        .takeWhile(n->n%2==0)
                .toList());*/
        // Q29: Group by dept for salary > 100,000, keeping empty lists for depts with 0 matches
        // Expected: {Finance=[Frank], HR=[], IT=[Charlie, Heidi]}
        // TODO: System.out.println("Q29: " + ...);
        /*employees.stream()
                .collect(Collectors.groupingBy(Employee::dept,
                        TreeMap::new,
                        Collectors.filtering(e -> e.salary > 100000,
                                Collectors.mapping(Employee::name,
                                        Collectors.toList()))));*/
        // Q30: Map<String, Set<String>> of dept -> unique skills using Collectors.flatMapping
        // Expected: {Finance=[Excel, SQL, Python], HR=[Recruiting, Excel, Onboarding], IT=[Java, Spring, Kafka, AWS, Docker, React, JavaScript, Microservices]}
        // TODO: System.out.println("Q30: " + ...);
        /*System.out.println("Q30: " + employees.stream()
                .collect(Collectors.groupingBy(Employee::dept,
                        TreeMap::new, Collectors.flatMapping(
                                e -> e.skills.stream(),
                                Collectors.toCollection(LinkedHashSet::new)))));*/
        // Q31: Sort nullableWords alphabetically with nulls placed last
        // Expected: [Java, Java, Kafka, Spring, null, null]
        // TODO: System.out.println("Q31: " + ...);
       /* System.out.println("Q31: " + nullableWords.stream()
                .sorted(Comparator.nullsLast(Comparator.naturalOrder())
                )
                .toList());*/
        // Q32: First 8 Fibonacci numbers using Stream.iterate
        // Expected: [0, 1, 1, 2, 3, 5, 8, 13]
        // TODO: System.out.println("Q32: " + ...);
//        IntStream.iterate(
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
       /* System.out.println("Q48: " + employees.stream()
                .sorted(Comparator.comparing(Employee::salary))
                .findFirst()
                .map(e -> e.name)
                .orElse("NotFound"));*/
        // Q49: Extract all present strings from optList using Optional::stream
        // Expected: [Java, Spring, Kafka]
        // TODO: System.out.println("Q49: " + ...);
        System.out.println("Q49: " +optList.stream()
                .flatMap(Optional::stream)
                .filter(Objects::nonNull)
                .toList());
        // Q50: Custom Collector.of() joining uppercase employee names with " | "
        // Expected: ALICE | BOB | CHARLIE | DIANA | EVAN | FRANK | GRACE | HEIDI
        // TODO: System.out.println("Q50: " + ...);
//        System.out.println("Q50: " +employees.stream().map(e->e.name.toUpperCase()).collect(Collectors.joining(" | ")));
    }

    record Employee(int id, String name, String dept, String city,
                    double salary, List<String> skills) {
    }

   /*  Select distinct salary from (SELECT salary,
    dense_rank over( order by salary desc) as rnk from
     employees) t where rnk=2;*/
   /*Delete from
    users where
    ID NOT
    IN (select min(id) from users grouup by email );*/
    
}


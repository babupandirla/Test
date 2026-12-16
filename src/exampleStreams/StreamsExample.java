package exampleStreams;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamsExample {

    public static void main(String[] args) {

        List<Integer> numbers= List.of(1,2,3,2,4,5,3,6,5,8,3,4,6);
        List<int[]> result1=numbers.stream().collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting())).entrySet()
                        .stream().filter(e->e.getValue()>1)
                .map( e -> new int[]{e.getKey(), e.getValue().intValue()}).toList();
        result1.forEach(arr -> System.out.println(Arrays.toString(arr)));
        List<String> result= Stream.of("banana","garage","native").toList();
//        result.forEach(System.out::println);
//        String s= "a new world where everything will be calculated based on money";
//        String longestString= Arrays.stream(s.split("\\s+")).max(Comparator.comparing(String::length)).orElse("Not Found");
//        System.out.println(longestString);
        List<Employee> employees = List.of(
                new Employee("Alice", "IT", 30, 85000.0),
                new Employee("Bob", "HR", 42, 62000.5),
                new Employee("Charlie", "IT", 25, 78000.0)
        );

       HashMap<String, Double>  deptAvgSalaryMap= employees.stream().collect(Collectors.groupingBy(Employee::dept,HashMap::new,Collectors.averagingDouble(Employee::salary)));
//        System.out.println(deptAvgSalaryMap);
        Map<Boolean,Long> partitionByAgeLists=
                employees.stream()
                .collect(Collectors.partitioningBy(e->e.age()>30,Collectors.counting()));
//        System.out.println(partitionByAgeLists);

       String  s = "aabbcccbbeeeeddd";
//        System.out.println(getContiguousMaxChar2(s));
        String s1= "abcabccbacb";
//        System.out.println(maxNonRepeatingSubString(s1));
//        System.out.println(getMaxNonRepeatSubString(s1));
    }

    public static String getContiguousMaxChar(String s){
        if(s==null || s.isBlank()) return "";
        char maxChar= s.charAt(0);
        int maxLen= 1, curLen= 1;
        for(int i=1;i< s.length();i++){
            //is same as max char
            if(s.charAt(i-1) == s.charAt(i)){
                curLen++;
                if(maxLen<curLen){
                    maxLen= curLen;
                    maxChar= s.charAt(i);
                }
            }else{
                curLen=1;
            }
        }
        return String.valueOf(maxChar).repeat(maxLen);
    }

    public static  String maxNonRepeatingSubString(String s){
        if(s==null || s.isBlank()) return "";
        Map<Character,Integer> charMap= new HashMap<>();
        int left=0, bestStart=0, maxLen=0;
        for(int right=0;right<s.length();right++){
            char c = s.charAt(right);
            if(charMap.containsKey(c) && charMap.get(c)>=left){
                left=charMap.get(c)+1;
            }
            charMap.put(c,right);
            if(right-left+1>maxLen){
                maxLen= right-left+1;
                bestStart=left;
            }
        }
        return s.substring(bestStart,bestStart+maxLen);
    }

    public static String getContiguousMaxChar2(String s){
        if(s== null || s.isBlank()) return "";
        int maxLen=1,  curLen=1;
        char  maxChar=s.charAt(0);
        for(int i=1;i<s.length();i++){
            //same case
            if(s.charAt(i)==s.charAt(i-1)){
                curLen++;
                if(maxLen<curLen){
                    maxLen=curLen;
                    maxChar=s.charAt(i);
                }
            }
            //different case
            else{
            curLen=1;
            }
        }
        return String.valueOf(maxChar).repeat(maxLen);
    }

    public  static String getMaxNonRepeatSubString(String s){
        if(s==null || s.isBlank()) return "";
        Map<Character, Integer> lastSeen= new HashMap<>();
        int left=0, bestStart=0, maxLen=1;
        for(int right=0;right<s.length();right++){
            char c= s.charAt(right);
            //if exists in map
            if(lastSeen.containsKey(c)&& lastSeen.get(c)>=left){
                left=lastSeen.get(c)+1;

            }
            //not exists in map
            lastSeen.put(c,right);
            if(right-left+1>maxLen){
                maxLen= right-left+1;
                bestStart=left;
            }
        }
        return s.substring(bestStart,bestStart+maxLen);
    }
}
record Employee(String name, String dept, int age, double salary) {}



package com.test.streams;

import java.util.*;
import java.util.stream.Collectors;

public class TestStreams {


    public static void main(String[] args) {

        // filter even list
        Integer[] arr = {1,2,3,4,5,6,7,8,9,10, 67,88,33,99,100};
        List<Integer> intList = Arrays.asList(arr);
        List<Integer> evenlist = intList.stream().filter( n -> (n%2) == 0).toList();
        System.out.println(evenlist);

        // find max in list
        Integer maxVal = intList.stream().max(Comparator.comparing(Integer::valueOf)).get();
        maxVal = intList.stream().max(Integer::compare).orElseThrow();
        System.out.println(maxVal);

        // sort list in descending order
        List<Integer> reverselist = intList.stream().sorted(Comparator.reverseOrder()).toList();
        System.out.println(reverselist);

        // 4. Count Strings with Specific Prefix
        String[] strArr = {"Abc", "Aty", "BCZ", "Bju", "Apq"};
        long countA  = Arrays.stream(strArr).filter( (o) -> o.startsWith("B")).count();
        System.out.println(countA);

        // 5. Find First Non-Repeated Character in a String
        String input = "swiss";
        Optional<Character> first =input.chars()
                .mapToObj( c -> (char) c)
                .filter( c -> input.indexOf(c) == input.lastIndexOf(c))
                .findFirst();
        System.out.println(first.orElse(null));

        //6. Convert List of Strings to Uppercase
        List<String> names = Arrays.asList("java", "stream", "api");
        //List<String> uppercase = names.stream().map(c -> c.toUpperCase()).toList();
        List<String> uppercase = names.stream().map(String :: toUpperCase).toList();
        System.out.println(uppercase);

        // 7. Sum of Numbers in a List
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        System.out.println(numbers.stream().mapToInt( i -> (int) i).sum());

        // 8. Check if Any String Matches a Condition.. Check if any string in a list contains “API”.
        List<String> strings = Arrays.asList("Java", "Stream API", "Lambda");
        System.out.println(strings.stream().filter(c -> c.contains("API")).count());
        System.out.println(strings.stream().anyMatch(c -> c.contains("API")));

        // 9. Find Duplicate Elements in a List
        List<Integer> numList = Arrays.asList(1, 2, 3, 4, 2, 5, 1);
        Set<Integer> set = new HashSet<>();
        List<Integer> duplicates = numList.stream().filter( i -> !set.add(i)).toList();
        System.out.println(duplicates);

        // 10. Group Strings by Length
        List<String> words = Arrays.asList("Java", "Stream", "API", "Code", "Fun");
        Map<Integer, List<String>> m =  new HashMap<>();
        m = words.stream().collect(Collectors.groupingBy(c -> c.length()));
        System.out.println(m);

        // 12. Concatenate Strings
        List<String> words1 = Arrays.asList("Stream", "API", "is", "powerful");
        String concatString = words1.stream().collect(Collectors.joining());
        concatString = words1.stream().reduce("", String::concat);
        System.out.println(concatString);

        // 13. Find the Longest String
        List<String> words2 = Arrays.asList("Java", "Stream", "API", "Development");
        System.out.println(words2.stream().reduce((o1,o2) -> o1.length() > o2.length() ? o1 : o2).orElse(null));

        // 14. Count Frequency of Characters in a String
        String input1 = "success";
        Map<Character, Integer> co = new HashMap<>();
        char[] ar = input1.toCharArray();
        for (char c : ar){
            if(!co.containsKey(c)){
                co.put(c ,1);
            }else{
                co.put(c, co.get(c) + 1);
            }
        }
        System.out.println(co);

    }

}


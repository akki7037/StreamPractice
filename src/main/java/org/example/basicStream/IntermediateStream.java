package org.example.basicStream;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class IntermediateStream {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(10, 20, 10, 30, 20, 10, 40);

        // 1) Frequency of each number
        Map<Integer, Long> frequency = numbers.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println("The frequency of numbers are : ");
        for(Map.Entry<Integer, Long> number : frequency.entrySet()){
            System.out.println("Key: "+number.getKey() +" -> value: "+number.getValue() );
        }

        // 2) Find the frequency of each character.
        String str = "programming";
        Map<Character, Long> charFrequency = str.chars().mapToObj(c-> (char) c).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println("The frequency of each character is : ");
        for(Map.Entry<Character, Long> character : charFrequency.entrySet()){
            System.out.println("Key: "+character.getKey() +" -> value: "+character.getValue() );
        }

        // 3) Find Duplicate Numbers
        List<Integer> duplicateNumbers = numbers.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream().filter(entry -> entry.getValue() > 1).map(Map.Entry :: getKey).toList();
        System.out.println("The duplicate values are : ");
        for (Integer number : duplicateNumbers) {
            System.out.println(number);
        }

        // 4) Find Duplicate Numbers
        Set<Integer> seen = new HashSet<>();

        Integer firstDuplicate = numbers.stream()
                .filter(number -> !seen.add(number))
                .findFirst()
                .orElse(null);
        System.out.println("The first duplicate number is : "+ firstDuplicate);

        // 5) First non repeated character
        String word = "swiss";
        char nonRepeatedCharacter = word.chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream().filter(entry -> entry.getValue() == 1).map(Map.Entry :: getKey).findFirst().get();
        System.out.println("The first non repeated character is : "+ nonRepeatedCharacter);

        // 6) Find second highest number
        List<Integer> numbers_2 = Arrays.asList(10, 20, 5, 30, 30, 15, 20);
        Integer secondHighest = numbers_2.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
        System.out.println("Second highest number is : "+ secondHighest);

        // 6) Find third highest number
        List<Integer> numbers_3 = Arrays.asList(10, 20, 5, 30, 30, 15, 20, 25);
        Integer thirdHighest = numbers_3.stream().distinct().sorted(Comparator.reverseOrder()).skip(2).findFirst().get();
        System.out.println("Third highest number is : "+ thirdHighest);

        // 7) Find common elements between two lists
        List<Integer> list1 = Arrays.asList(10, 20, 30, 40, 50);
        List<Integer> list2 = Arrays.asList(30, 40, 60, 70, 80);

        List<Integer> commonElements = list1.stream().filter(list2::contains).toList();
        System.out.println("The common elements in two lists are : ");
        for(Integer element : commonElements){
            System.out.println(element);
        }

        // 8) Find elements present in list1 but not in list2
        List<Integer> list_1 = Arrays.asList(10, 20, 30, 40, 50);
        List<Integer> list_2 = Arrays.asList(30, 40, 60, 70, 80);

        List<Integer> uncommonElements = list1.stream().filter(element -> !list_2.contains(element)).toList();
        System.out.println("The elements present in list_1 but not in list_2 are : ");
        for(Integer element : uncommonElements){
            System.out.println(element);
        }

        // 9) Partition even and odd numbers
        List<Integer> numbers_4 = Arrays.asList(10, 15, 20, 25, 30, 35, 40);
        Map<Boolean, List<Integer>> partitionedNumbers = numbers_4.stream()
                .collect(Collectors.partitioningBy(x-> x%2 == 0));
        System.out.println("The Partitioned numbers are : ");
        System.out.println("Even numbers : "+partitionedNumbers.get(true));
        System.out.println("Odd numbers : "+partitionedNumbers.get(false));
    }
}

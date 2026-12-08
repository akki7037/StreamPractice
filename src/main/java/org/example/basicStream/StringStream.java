package org.example.basicStream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class StringStream {

    public static void main(String[] args) {

        List<String> names = Arrays.asList( "Aakash", "Rahul", "Amit", "Ankit", "Rahul", "Rohit", "Amit");

        // 1)Find all names that start with "A".
        List<String> namesStartingWithA = names.stream().filter(name-> name.startsWith("A")).toList();
        System.out.println("The names starting with letter A are : ");
        namesStartingWithA.forEach(System.out::println);

        // 2) Find all names containing "it".
        List<String> namesContainingIt = names.stream().filter(name-> name.contains("it")).toList();
        System.out.println("The names containing it are : ");
        namesContainingIt.forEach(System.out::println);

        // 3) Convert all names to uppercase.
        List<String> namesInUpperCase = names.stream().map(name -> name.toUpperCase()).toList();
        System.out.println("The names after converting to uppercase are : ");
        namesInUpperCase.forEach(System.out::println);

        // 4) Sort the names alphabetically.
        List<String> alphabeticallySortedNames = names.stream().sorted().toList();
        System.out.println("The names after sorting them alphabetically : ");
        alphabeticallySortedNames.forEach(System.out::println);

        // 5) Sort the names based on their length.
        List<String> lengthBasedSortedNames = names.stream().sorted(Comparator.comparing(String::length)).toList();
        System.out.println("The names after sorting them based on the length : ");
        lengthBasedSortedNames.forEach(System.out::println);

        //6) Find the longest name from the list.
        String longestName = names.stream().max(Comparator.comparing(String::length)).orElse("");
        System.out.println("The longest name in the array is : "+longestName);

        // 7) Count how many names start with "A".
        long count = names.stream().filter(name-> name.startsWith("A")).count();
        System.out.println("Total names start with A are : "+count);

        // 8) Remove duplicate names from the list.
        List<String> uniqueNames = names.stream().distinct().toList();
        System.out.println("Unique names are : ");
        uniqueNames.forEach(System.out::println);

        // 9) Join all names into a single String separated by ", ".
        String concatenatedName = names.stream().collect(Collectors.joining(", "));
        System.out.println("Concated name is : "+concatenatedName);

        // 10) Find the first name whose length is greater than 5.
        String firstBigName = names.stream().filter(name -> name.length() > 5).findFirst().orElse("");
        System.out.println("First name whose length is greater than 5 is : "+firstBigName);

    }
}

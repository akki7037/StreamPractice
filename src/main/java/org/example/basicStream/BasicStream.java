package org.example.basicStream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class BasicStream {
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(10, 5, 20, 15, 10, 30, 25);

        // 1) Find all even numbers
        List<Integer> evenNumbers = numbers.stream().filter(x-> x%2 == 0).toList();
        System.out.println("All even numbers are : ");
        evenNumbers.forEach(System.out::println);

        // 2) Numbers greater than 15
        List<Integer> largerNumbers = numbers.stream().filter(x-> x>15).toList();
        System.out.println("Numbers greater than 15 are : ");
        largerNumbers.forEach(System.out::println);

        // 3) Convert Every number into its square
        List<Integer> numbersSquare = numbers.stream().map(x-> x*x).toList();
        System.out.println("The squares of the numbers are :");
        numbersSquare.forEach(System.out::println);

        // 4) Return distinct number
        List<Integer> uniqueNumbers = numbers.stream().distinct().toList();
        System.out.println("The distinct numbers are : ");
        uniqueNumbers.forEach(System.out::println);

        // 5) Find the maximum number
        int maxNumber = numbers.stream().max(Integer::compareTo).get();
//        int maxNumber = numbers.stream().mapToInt(Integer::intValue).max().orElse(0);
//        int maxNumber = numbers.stream().max((x,y)-> x.compareTo(y)).orElse(0);
        System.out.println("The maximum number is : "+maxNumber);

        // 6) Find the minimum number
        int minNumber = numbers.stream().min(Integer::compareTo).orElse(0);
        System.out.println("The minimum number is : "+ minNumber);

        // 7) Sort in ascending order
        List<Integer> sortedListInAscOrder = numbers.stream().sorted().toList();
        System.out.println("List sorted in ascending order");
        sortedListInAscOrder.forEach(System.out::println);

        // 8) Sort in descending order
        // List<Integer> sortedListInDescOrder = numbers.stream().sorted((x,y)-> y.compareTo(x)).toList();
        List<Integer> sortedListInDescOrder = numbers.stream().sorted(Comparator.reverseOrder()).toList();
        System.out.println("List sorted in descending order");
        sortedListInDescOrder.forEach(System.out::println);

        // 9) Count how many numbers are greater than 15
        long greaterThan15Count = numbers.stream().filter(x-> x>15).count();
        System.out.println("The count of numbers greater than 15 is : "+ greaterThan15Count);

        // 10) Calculate the sum of all numbers using Stream API.
        long sum = numbers.stream().mapToLong(Integer::longValue).sum();
        // long sum = numbers.stream().reduce((a,b)->(a+b)).get();
        System.out.println("The sum of array elements is : "+sum);
    }


}

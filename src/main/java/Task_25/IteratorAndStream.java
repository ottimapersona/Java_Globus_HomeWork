package Task_25;

import java.util.*;
import java.util.stream.Collectors;

public class IteratorAndStream {

    public static void removeEvenNumbers(List<Integer> numbers) {
        Iterator<Integer> iterator = numbers.iterator();
        while (iterator.hasNext()) {
            Integer number = iterator.next();
            if (number % 2 == 0) {
                iterator.remove();
            }
        }
    }

    public static List<String> flattenAndSort(List<List<String>> nestedList) {
        return nestedList.stream()
                .flatMap(List::stream)
                .distinct()
                .sorted(Comparator.comparingInt(String::length))
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        // Задача 1
        List<Integer> numbers = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10));
        System.out.println("Исходный список: " + numbers);
        removeEvenNumbers(numbers);
        System.out.println("После удаления чётных: " + numbers);

        System.out.println("\n========================================\n");

        // Задача 2
        List<List<String>> nestedList = List.of(
                List.of("Java", "Python", "Java"),
                List.of("Go", "Rust", "Python"),
                List.of("JavaScript", "TypeScript", "Go"),
                List.of("C", "C++", "Java")
        );

        System.out.println("Исходный вложенный список:");
        nestedList.forEach(System.out::println);

        List<String> result = flattenAndSort(nestedList);
        System.out.println("\nРезультат:");
        System.out.println(result);
    }
}

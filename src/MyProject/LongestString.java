package MyProject;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class LongestString {
    public static void main(String[] args) {
        List<String> strings = Arrays.asList("apple", "banana", "kiwi", "strawberry");
       String longest = strings.stream()
                               .max(Comparator.comparingInt(String::length))
                               .orElse(""); // Handle empty list
        System.out.println("Longest string: " + longest);  // Output: strawberry
    }
}

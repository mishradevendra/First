package MyProject;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class RemoveDuplicate {
    public static void main(String[] args) {
        List<Integer> numberList = Arrays.asList(10, 20, 25, 30, 25, 25,10, 50, 56);
        Map<Integer, Long> duplicatesWithCount = numberList.stream().collect(Collectors.
                groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream().filter(entry -> entry.getValue() > 1)
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

        System.out.println(duplicatesWithCount);  // Output: {10=2, 25=2}

        //   List<Integer> collect = numberList.stream().distinct().collect(Collectors.toList());//[20,30, 25, 10, 50, 56]
        // System.out.println(collect);
    }
}

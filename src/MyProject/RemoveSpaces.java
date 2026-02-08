package MyProject;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class RemoveSpaces {
    public static void main(String[] args) {
        //Find Duplicate character count?
        String str = "  My     name  is       Devendra  Mishra  ";

        Map<Character, Long> removedSpaces = str.chars().filter(ch -> ch != ' ')
                .mapToObj(c -> (char) c).collect(Collectors
                        .groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream().filter(value -> value.getValue() > 1)
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
        System.out.println(removedSpaces);
        // .forEach((k, v) -> System.out.println(k+"  "+v));
    }
}

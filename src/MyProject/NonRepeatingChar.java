package MyProject;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
// first repeating ,Non repeating,second repeation, non repeation
public class NonRepeatingChar {
    public static void main(String[] args) {
        String str = "devendra";
        Map.Entry<String, Long> stringLongEntry = Arrays.stream(str.split(""))
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap ::new, Collectors.counting()))
                .entrySet().stream().filter(value -> value.getValue() == 1)
               // .skip(1)
                .findFirst().get();
        System.out.println(stringLongEntry);

    }
}

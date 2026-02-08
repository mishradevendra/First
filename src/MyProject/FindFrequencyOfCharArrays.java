package MyProject;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class FindFrequencyOfCharArrays {
    public static void main(String[] args) {
        char[] ch = {'d','e','v','e','n','d','r','a'};
        // Java 7 Solution
        Map<Character, Integer> freq = new HashMap<>();
        for (char c : ch) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }
        System.out.println("Java 7: " + freq);
        // Java 8 Solution
        Map<Character, Long> freqrency8 = IntStream.range(0, ch.length).mapToObj(c -> ch[c])
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println("Java 8: " + freqrency8);

       // String Arrays frequency
       // String [] st = {"devendra","pratap","mishra"};
       // for(String str : st) {
           /* Map<Character, Long> collect = str.chars().mapToObj(c -> (char) c)
                    .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
            System.out.println(collect);*/
       // }

    }
}

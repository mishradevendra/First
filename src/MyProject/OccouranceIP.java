package MyProject;

import java.util.Arrays;
import java.util.function.Function;
import java.util.stream.Collectors;

public class OccouranceIP {
    public static void main(String[] args) {
        String [] input = {"192.168.0.1","10.0.0.1","192.168.0.1"};

        Arrays.stream(input).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
         .entrySet()
                .stream()
                .forEach( v -> System.out.println (v.getKey() +" : "+v.getValue()));
       // System.out.println(collect);




    }
}

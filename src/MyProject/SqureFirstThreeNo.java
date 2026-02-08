package MyProject;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SqureFirstThreeNo {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
        List<Integer> collect = list.stream().filter(no -> no % 2 == 0)
                .limit(3)
                .map(x -> x * x).collect(Collectors.toList());
        System.out.println(collect);
    }
}

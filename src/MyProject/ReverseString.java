package MyProject;

import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ReverseString {
    public static void main(String[] args) {
        String str = "Happy Coding";
       /* String reverse = str.chars().mapToObj(ch -> String.valueOf((char) ch))
                .reduce("", (rev, ch) -> ch + rev);*///gnidoC yppaH
 String reverse = Stream.of(str.split(" "))
        .map(word -> new StringBuilder(word)
                .reverse()).collect(Collectors.joining(" ")); //yppaH gnidoC
        System.out.println(reverse);
    }
}

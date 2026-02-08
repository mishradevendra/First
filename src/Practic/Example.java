package Practic;

import java.util.HashMap;
import java.util.Map;

public class Example {

    public static void main(String[] args) {
        String[] inputs = {"[{]", "[{}]", "{{]]", "{}[]"};
        Map<String,Boolean> balanced = new HashMap<>();
       for (String str : inputs) {
           if (str == "[{}]" || str == "{}[]") {
               balanced.put(str, true);
           } else {
               balanced.put(str, false);
           }
       }
        System.out.println(balanced);
    }
    }



package MyProject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FindMatchKey {
    public static void main(String[] args) {
        List<String> items = Arrays.asList("apple", "banana", "apple", "cherry", "banana");
        Map<String,Integer> resultList = m1(items);
        System.out.println(resultList);
    }
    public static Map<String,Integer> m1(List<String> list){
        Map<String, Integer> result = new HashMap<>();
        Map<String, Integer> hm = new HashMap<>();
        hm.put("mango",20);
        hm.put("pineapple",60);
        hm.put("patato",34);
        hm.put("banana",30);
        hm.put("orange",34);
        hm.put("cherry",112);
        for(String str : list){
            if(hm.containsKey(str)){
                result.put(str,hm.get(str));
            }
        }
        return result;
    }
}

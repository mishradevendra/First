package MyProject;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class Demo {
    public static void main(String[] args) {
        HashMap<String,Integer> map =new HashMap<>();
        map.put("b", 4);
        map.put("d", 3);
        map.put("c", 1);
        map.put("a", 2);

       Map<String,Integer> m1 =  mapMethod(map);
        System.out.println(m1);//c1a2d3b4
    }
    public static Map<String,Integer>  mapMethod(Map<String,Integer> m1) {
        Map<String, Integer> collect = m1.entrySet()
                .stream().sorted(Map.Entry.comparingByKey())
                .collect(Collectors
                        .toMap(Map.Entry::getKey, Map.Entry::getValue , (e1, e2) -> e1, LinkedHashMap::new));
        // for(Map.Entry<String,Integer> hm :m1.entrySet()){
        //  hm.getValue()

        return collect;
        // System.out.println(collect);
    }
}

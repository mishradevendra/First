package MyProject;

import java.util.HashMap;
import java.util.Map;

public class LongestSubStringLength {
    public static void main(String[] args) {
        String str = "abcabcbb";
        int strat = 0;
        int maxLength = 0;
        Map<Character, Integer> hashMap = new HashMap<>();

        for(int end =0; end < str.length(); end++){
            char c = str.charAt(end);
            if(hashMap.containsKey(c) && hashMap.get(c) >= strat){
                strat = hashMap.get(c) + 1;
            }
            hashMap.put(c, end);
            maxLength = Math.max(maxLength, end - strat +1);
        }
        System.out.println(maxLength);
    }
}

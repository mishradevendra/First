package MyProject;

import java.util.*;

public class TwoSumAllIndex {
    public static List<int[]> sum(int[] arr, int target) {
        Map<Integer, List<Integer>> hashMap = new HashMap<>();  // value -> list of indices
        List<int[]> result = new ArrayList<>();
        
        for (int i = 0; i < arr.length; i++) {
            int num = target - arr[i];
            if (hashMap.containsKey(num)) {

                for (int prevIndex : hashMap.get(num)) {
                    result.add(new int[]{prevIndex, i});  // All pairs
                }
            }
            hashMap.computeIfAbsent(arr[i], k -> new ArrayList<>()).add(i);  // Add current
        }
        return result;
    }
    
    public static void main(String[] args) {
        List<int[]> pairs = sum(new int[]{2, 5, 11, 15, 1}, 16);
        for (int[] pair : pairs) {
            System.out.print("[" + pair[0] + "," + pair[1] + "] ");
        }

    }
}

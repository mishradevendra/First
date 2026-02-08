package MyProject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSum {

    public static int[] sum(int[] arr, int target){
        Map<Integer,Integer> hashMap = new HashMap<>();
        for(int i =0; i< arr.length; i++) {
            int num = target - arr[i];
            if(hashMap.containsKey(num)){
                return  new int []{hashMap.get(num) , i}; //{mapAvailbleIndex , index}
            }
            hashMap.put(arr[i] , i);
        }
        return new int[]{};
    }
    public static void main(String[] args) {
        int[] sum = sum(new int[]{2, 7, 9, 11, 15, 1}, 16);
        System.out.println(Arrays.toString(sum));
    }

}

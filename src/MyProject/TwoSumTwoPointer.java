package MyProject;

public class TwoSumTwoPointer {
    public static void main(String[] args) {
        int [] arr = {8,9,3,4,5,6,7};
      //  Arrays.sort(arr); // For unsorted array
        int target = 11;
        int start = 0;
        int end = arr.length-1;
        while (start < end){
        int result = arr[start] + arr[end];
        if(result == target){
            System.out.println(start +" : "+ end);
          //  end--;
         //  start++; // To print all pair sum
           break; // to print first pair sum(remove for all pair sum)
        } else if (result > target) {
            end--;
        }else {
            start++;
        }
        }
    }
}

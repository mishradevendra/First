package MyProject;

public class ReverseArrays {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8,9};
        for(int i = arr.length-1; i>=0; i--){
            System.out.print(arr[i]+" ");
        }

       /* int[] reverse = new int[arr.length]; // same length

        int j = 0;
        for (int i = arr.length - 1; i >= 0; i--) {
            reverse[j] = arr[i]; // copy value, not array
            j++;
        }

        System.out.print("Reverse arrays are: ");
        for (int i = 0; i < reverse.length; i++) {
            System.out.print(reverse[i] + " ");
        }*/
    }
}


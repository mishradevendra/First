package MyProject;

public class FiboncciNo {
    public static void main(String[] args) {
        int first=0;
        int second=1;
        int target =5;
        System.out.print(first +" "+second+" ");
for(int i = 2; i< target; i++){
    int next = first+second;
    System.out.print(next +" ");
    first = second;
    second = next;
}
    }
}

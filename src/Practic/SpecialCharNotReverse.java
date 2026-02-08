package Practic;

public class SpecialCharNotReverse {
    public static void main(String[] args) {
        String input = "A-BC&EFG*I";
        StringBuilder sb = new StringBuilder(input);
        
        // Reverse the string
        String output = sb.reverse().toString();
        
        System.out.println("Input : " + input);
        System.out.println("Output : " + output);
    }
}
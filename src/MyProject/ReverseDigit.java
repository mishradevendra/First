package MyProject;
//A palindrome is a number that reads the same backward as forward.
// For example, 121, 1331, and 4554 are palindromes because they remain
// the same when their digits are reversed
public class ReverseDigit {
    public static void main(String[] args) {
        int no = 12345;
        int rev = 0;
        while (no>0) {
            // Get the last digit
            int lastDigit = no % 10;
            // Append it to the reversed number
            rev = rev * 10 + lastDigit;
            // Remove the last digit from n
            no = no / 10;
        }
        System.out.print("Reverse Digit is : " + rev);
    }
}

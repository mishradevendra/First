package MyProject;

import java.util.Scanner;

public class PalindromeNumber {
    public static boolean isPalindrome(int num) {
        if (num < 0) return false;
        int original = num;
        int reversed = 0;
        while (num > 0) {
            reversed = reversed * 10 + num % 10;
            num /= 10;
        }
        return original == reversed;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        System.out.println(num + " is" + (isPalindrome(num) ? "" : " not") + " a palindrome.");
        sc.close();
    }
}

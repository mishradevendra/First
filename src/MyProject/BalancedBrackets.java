package MyProject;

import java.util.Stack;

public class BalancedBrackets {
    public static void main(String[] args) {
        String[] inputs = {"[{]", "[{}]", "{{]]", "{}[]"};

        for (String input : inputs) {
            boolean result = isBalanced(input);
            System.out.println(input + " - " + result);
        }
    }

    public static boolean isBalanced(String str) {
        Stack<Character> stack = new Stack<>();

        for (char c : str.toCharArray()) {
            if (c == '{' || c == '[' || c == '(') {
                stack.push(c);
            } else if (c == '}' || c == ']' || c == ')') {
                if (stack.isEmpty()) return false;
                char top = stack.pop();
                if (!matches(top, c)) return false;
            }
        }

        return stack.isEmpty();
    }

    private static boolean matches(char open, char close) {
        return (open == '{' && close == '}') ||
               (open == '[' && close == ']') ||
               (open == '(' && close == ')');
    }
}
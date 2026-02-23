import java.util.*;

public class ParenthesesValidator {

    public static boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();

        for (char c : s.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                // Push opening brackets onto the stack
                stack.push(c);
            } else {
                // If stack is empty or top doesn't match, return false
                if (stack.isEmpty()) return false;

                char top = stack.pop();
                if ((c == ')' && top != '(') ||
                    (c == ']' && top != '[') ||
                    (c == '}' && top != '{')) {
                    return false;
                }
            }
        }

        // Stack should be empty if all brackets are valid
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        String[] testCases = {"()", "()[]{}", "(]", "([])", "([)]"};

        for (String s : testCases) {
            System.out.println("Input: " + s + " -> " + isValid(s));
        }
    }
}
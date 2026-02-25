import java.util.Stack;

public class UseCase5PalindromeCheckerApp {
    public static void main(String[] args) {
        String input = "madam";
        System.out.println("Input : " + input);

        Stack<Character> stack = new Stack<>();

        for (char c : input.toCharArray()) stack.push(c);

        boolean isPalindrome = true;

        for (char c : input.toCharArray()) {
            char top = stack.peek();
            if (top != c) {
                isPalindrome = false;
                break;
            }
        }

        System.out.println("Is palindrome? : " + isPalindrome);
    }
}

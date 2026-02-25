public class UseCase3PalindromeCheckerApp {
    public static void main(String[] args) {
        String input = "madam";
        int inputLength = input.length();

        StringBuilder inputReversed = new StringBuilder();
        for (int i = inputLength - 1; i >= 0; i--) {
            inputReversed.append(input.charAt(i));
        }

        System.out.println("Input : " + input);
        System.out.println("Is it a palindrome? : " + input.equalsIgnoreCase(inputReversed.toString()));
    }
}
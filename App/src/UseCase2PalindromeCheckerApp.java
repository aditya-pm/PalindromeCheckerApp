public class UseCase2PalindromeCheckerApp {
    public static void main(String[] args) {
        String input = "madam";
        int inputLength = input.length();

        for (int i = 0; i < inputLength / 2; i++) {
            if (input.charAt(i) != input.charAt(inputLength - i - 1)) {
                System.out.println("Is it a palindrome? : false");
                return;
            }
        }

        System.out.println("Input : " + input);
        System.out.println("Is it a palindrome? : true");
    }
}
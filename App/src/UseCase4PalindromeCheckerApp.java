public class UseCase4PalindromeCheckerApp {
    public static void main(String[] args) {
        String input = "madam";
        System.out.println("Input : " + input);

        char[] inputArray = input.toCharArray();
        int inputArrayLength = inputArray.length;

        for (int i = inputArrayLength - 1; i >= 0; i--) {
            if (inputArray[i] != inputArray[inputArrayLength - 1 - i]) {
                System.out.println("Is it a palindrome? : false");
            }
        }

        System.out.println("Is it a palindrome? : true");
    }
}

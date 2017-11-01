import java.util.Arrays;

public class TwoPointers {
    // Interview version: ASCII input, ignoring punctuation, spaces, and case.
    static boolean isPalindrome(String text) {
        int left = 0;
        int right = text.length() - 1;
        while (left < right) {
            char first = text.charAt(left);
            char last = text.charAt(right);
            if (!Character.isLetterOrDigit(first)) {
                left++;
            } else if (!Character.isLetterOrDigit(last)) {
                right--;
            } else {
                if (Character.toLowerCase(first) != Character.toLowerCase(last)) {
                    return false;
                }
                left++;
                right--;
            }
        }
        return true;
    }

    static void moveZeroes(int[] numbers) {
        int write = 0;
        for (int read = 0; read < numbers.length; read++) {
            if (numbers[read] != 0) {
                numbers[write++] = numbers[read];
            }
        }
        Arrays.fill(numbers, write, numbers.length, 0);
    }

    public static void main(String[] args) {
        System.out.println(isPalindrome("A man, a plan, a canal: Panama"));
        System.out.println(isPalindrome("race a car"));
        int[] numbers = {0, 1, 0, 3, 12};
        moveZeroes(numbers);
        System.out.println(Arrays.toString(numbers));
    }
}

package level2;

/**
 * Bai 2: Kiem tra chuoi doi xung (palindrome)
 * Input: "madam" -> true
 * Input: "hello" -> false
 */
public class Palindrome {

    public static boolean isPalindrome(String input) {
        int left = 0;
        int right = input.length() - 1;

        while (left < right) {
            if (input.charAt(left) != input.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }

    public static void main(String[] args) {
        System.out.println(isPalindrome("madam")); // true
        System.out.println(isPalindrome("hello")); // false
    }
}

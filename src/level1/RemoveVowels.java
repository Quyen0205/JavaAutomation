package level1;

/**
 * Bai 1: Xoa nguyen am trong chuoi
 * Khong su dung cac ham co san de xoa ky tu.
 * Input: "Cybersoft" -> "Cbrsft"
 * Input: "hello" -> "hll"
 */
public class RemoveVowels {

    public static String removeVowels(String input) {
        String result = "";
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            char lower = Character.toLowerCase(c);
            if (lower != 'a' && lower != 'e' && lower != 'i' && lower != 'o' && lower != 'u') {
                result += c;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(removeVowels("Cybersoft")); // Cbrsft
        System.out.println(removeVowels("hello"));     // hll
    }
}

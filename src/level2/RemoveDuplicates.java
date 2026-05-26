package level2;

/**
 * Bai 3: Xoa ky tu lap lai trong chuoi, giu lai ky tu xuat hien dau tien
 * Input: "programming" -> "progamin"
 * Input: "abca" -> "abc"
 */
public class RemoveDuplicates {

    public static String removeDuplicates(String input) {
        String result = "";

        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            boolean found = false;
            for (int j = 0; j < result.length(); j++) {
                if (result.charAt(j) == c) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                result += c;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        System.out.println(removeDuplicates("programming")); // progamin
        System.out.println(removeDuplicates("abca"));        // abc
    }
}

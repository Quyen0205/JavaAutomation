package level1;

/**
 * Bai 5: In chu cai dau cua moi tu
 * Input: "Xin chao cac ban" -> "X C C B"
 * Input: "Hello World" -> "H W"
 */
public class FirstLetterOfEachWord {

    public static String getFirstLetters(String input) {
        if (input == null || input.trim().isEmpty()) {
            return "";
        }

        String result = "";
        boolean newWord = true;

        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (c != ' ') {
                if (newWord) {
                    if (!result.isEmpty()) {
                        result += " ";
                    }
                    result += Character.toUpperCase(c);
                    newWord = false;
                }
            } else {
                newWord = true;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        System.out.println(getFirstLetters("Xin chao cac ban")); // X C C B
        System.out.println(getFirstLetters("Hello World"));       // H W
    }
}

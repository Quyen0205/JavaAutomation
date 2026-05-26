package level1;

/**
 * Bai 4: Dem so tu trong mot chuoi
 * Input: "Xin chao cac ban" -> 4
 * Input: "Hello World" -> 2
 */
public class CountWords {

    public static int countWords(String input) {
        if (input == null || input.trim().isEmpty()) {
            return 0;
        }

        int count = 0;
        boolean inWord = false;

        for (int i = 0; i < input.length(); i++) {
            if (input.charAt(i) != ' ') {
                if (!inWord) {
                    count++;
                    inWord = true;
                }
            } else {
                inWord = false;
            }
        }

        return count;
    }

    public static void main(String[] args) {
        System.out.println(countWords("Xin chao cac ban")); // 4
        System.out.println(countWords("Hello World"));       // 2
    }
}

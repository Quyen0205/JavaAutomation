package level1;

/**
 * Bai 3: Tinh tong cac so chan tu 0 den n
 * Input: 10 -> 30
 * Input: 5 -> 6
 */
public class SumEvenNumbers {

    public static int sumEven(int n) {
        int sum = 0;
        for (int i = 0; i <= n; i++) {
            if (i % 2 == 0) {
                sum += i;
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        System.out.println(sumEven(10)); // 30
        System.out.println(sumEven(5));  // 6
    }
}

package level1;

/**
 * Bai 2: Tim gia tri lon thu hai trong mang
 * Neu mang co it hon 2 phan tu, tra ve Integer.MIN_VALUE.
 * Input: [1,3,4,5,0,2] -> 4
 * Input: [10,5,10] -> 5
 * Input: [3] -> Integer.MIN_VALUE
 */
public class SecondLargest {

    public static int findSecondLargest(int[] arr) {
        if (arr.length < 2) {
            return Integer.MIN_VALUE;
        }

        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > max) {
                secondMax = max;
                max = num;
            } else if (num > secondMax && num != max) {
                secondMax = num;
            }
        }

        return secondMax;
    }

    public static void main(String[] args) {
        System.out.println(findSecondLargest(new int[]{1, 3, 4, 5, 0, 2})); // 4
        System.out.println(findSecondLargest(new int[]{10, 5, 10}));         // 5
        System.out.println(findSecondLargest(new int[]{3}));                 // Integer.MIN_VALUE
    }
}

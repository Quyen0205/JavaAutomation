package level3;

import java.util.Arrays;

/**
 * Bai 1: Two Sum II - Input Array Is Sorted
 * Tim 2 so trong mang da sap xep co tong bang target, tra ve chi so (bat dau tu 1).
 * Input: numbers=[2,7,11,15], target=9 -> [1,2]
 */
public class TwoSumSorted {

    public static int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;

        while (left < right) {
            int sum = numbers[left] + numbers[right];
            if (sum == target) {
                return new int[]{left + 1, right + 1};
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }

        return new int[]{};
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(twoSum(new int[]{2, 7, 11, 15}, 9))); // [1, 2]
    }
}

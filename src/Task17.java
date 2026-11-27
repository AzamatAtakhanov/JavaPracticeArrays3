import java.util.Arrays;
import java.util.Scanner;

public class Task17 {
    public static void main(String[] args) {
        int[] nums = {1,3,5,2,4,6};
        int[] numsDouble = new int[nums.length];

        for (int i = 0; i < nums.length; i++) {
            numsDouble[i] = nums[i] * 2;
        }

        System.out.print("Nums: ");
        for (int num : nums) {
            System.out.print(num + " ");
        }
        System.out.println();

        System.out.print("Nums double: ");
        for (int num : numsDouble) {
            System.out.print(num + " ");
        }
    }
}

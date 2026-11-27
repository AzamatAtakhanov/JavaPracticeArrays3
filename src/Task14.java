import java.util.Scanner;

public class Task14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] nums = {4,12,7,20,3};

        System.out.print("Enter a limit: ");
        int limit = sc.nextInt();

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > limit) {
                nums[i] = limit;
            }
            System.out.print(nums[i] + " ");
        }
    }
}

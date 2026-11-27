public class Task13 {
    public static void main(String[] args) {
        int[] nums = {5, 2, 8, 2, 7};
        int target = 2;

        for (int i = 0; i < nums.length; i++){
            if (nums[i] == target) {
                System.out.println("Index: " + i);
                return;
            }
        }
        System.out.println("Not found");
    }
}

public class Task12 {
    public static void main(String[] args) {
        int[] nums = {3,5,6,7,9,0};
        int count = 0;

        for (int num : nums)
            if (num % 3 == 0)
                count++;

        System.out.println("Numbers divisible by 3: " + count);
    }
}

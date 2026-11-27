public class Task18 {
    public static void main(String[] args) {
        int[] nums1 = {1,2,3,4};
        int[] nums2 = {1,8,3,9};
        int count = 0;

        for (int i = 0; i < nums1.length; i++) {
            if (nums1[i] == nums2[i]) {
                count++;
            }
        }

        System.out.println("Matches: " + count);
    }
}

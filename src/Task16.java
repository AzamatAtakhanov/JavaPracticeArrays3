import java.util.Scanner;

public class Task16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] prices = new int[6];
        int passedCount = 0;

        for (int i = 0; i < prices.length; i++) {
            prices[i] = sc.nextInt();
            if (prices[i] >= 60) {
                passedCount++;
            }
        }

        System.out.println("Passed: " + passedCount);
    }
}

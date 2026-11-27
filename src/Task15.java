public class Task15 {
    public static void main(String[] args) {
        int[] prices = {10,20,15,5,25};
        int total = 0;
        float average = 0;

        for (int i = 0; i < prices.length; i++)
        {
            total += prices[i];
        }

        average = (float) total / prices.length;

        System.out.println("Total: " + total + "; average: " + average);
    }
}

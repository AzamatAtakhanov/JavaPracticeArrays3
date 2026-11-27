public class Task19 {
    public static void main(String[] args) {
        int[][] matrix = {{1,2,3},{4,5,6},{7,8,9}};

        String separator = "";
        for (int[] row : matrix) {
            int rowSum = 0;
            for (int num : row) {
                rowSum += num;
            }
            System.out.print(separator + rowSum);
            separator = ", ";
        }
    }
}

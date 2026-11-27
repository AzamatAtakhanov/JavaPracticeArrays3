public class Task20 {
    public static void main(String[] args) {
        int[][] matrix = {{2,8,3,1},{9,4,6,5},{7,0,11,2}};

        String separator = "";
        for (int[] row : matrix) {
            int maxNum = row[0];
            for (int num : row) {
                if (num > maxNum) {
                    maxNum = num;
                }
            }
            System.out.print(separator + maxNum);
            separator = ", ";
        }
    }
}

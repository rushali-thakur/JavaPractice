import java.util.Arrays;

public class MatrixSubtraction {
    public static void main(String[] args) {
        int[][] A = {{10, 20}, {15, 20}};
        int[][] B = {{5, 10}, {5, 10}};
        int[][] result = new int[2][2];
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                result[i][j] = A[i][j] - B[i][j];
            }
        }
        for (int[] r : result) {
            System.out.println(Arrays.toString(r));
        }
    }
}

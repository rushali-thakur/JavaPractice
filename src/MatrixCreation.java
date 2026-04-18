import java.util.Arrays;
import java.util.Scanner;
public class MatrixCreation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter rows no :");
        int rows = sc.nextInt();
        System.out.println("enter cols no :");
        int cols = sc.nextInt();
        int[][] data = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                data[i][j] = sc.nextInt();
            }
        }
        //print
        for (int[] r : data) {
            System.out.println(Arrays.toString(r));
        }

    }
}
